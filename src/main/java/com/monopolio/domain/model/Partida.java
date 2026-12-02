package main.java.com.monopolio.domain.model;

import main.java.com.monopolio.application.observer.EventoJogo;
import main.java.com.monopolio.application.observer.JogoObserver;
import main.java.com.monopolio.domain.casa.Casa;
import main.java.com.monopolio.domain.casa.Propriedade;
import main.java.com.monopolio.domain.command.CartaCommand;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Partida {
    private final Tabuleiro tabuleiro;
    private final List<Jogador> jogadores;
    private final Dado dado1;
    private final Dado dado2;
    private final List<CartaCommand> baralho;
    private final int limiteRodadas;
    private final List<JogoObserver> observers;

    private int indiceBaralho;
    private int indiceJogadorAtual;
    private int rodadaAtual;
    private boolean encerrada;
    private int ultimoValorDados;
    private Propriedade propriedadePendenteCompra;

    public Partida(
            Tabuleiro tabuleiro,
            List<Jogador> jogadores,
            Dado dado1,
            Dado dado2,
            List<CartaCommand> baralho,
            int limiteRodadas
    ) {
        this.tabuleiro = tabuleiro;
        this.jogadores = new ArrayList<>(jogadores);
        this.dado1 = dado1;
        this.dado2 = dado2;
        this.baralho = new ArrayList<>(baralho);
        this.limiteRodadas = limiteRodadas;
        this.observers = new ArrayList<>();
        this.indiceBaralho = 0;
        this.indiceJogadorAtual = 0;
        this.rodadaAtual = 1;
        this.encerrada = false;
        this.ultimoValorDados = 0;
        this.propriedadePendenteCompra = null;
    }

    public void adicionarObserver(JogoObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void notificar(String tipo, String mensagem) {
        EventoJogo evento = new EventoJogo(tipo, mensagem);
        for (JogoObserver observer : observers) {
            observer.onEvento(evento);
        }
    }

    public Tabuleiro getTabuleiro() {
        return tabuleiro;
    }

    public List<Jogador> getJogadores() {
        return Collections.unmodifiableList(jogadores);
    }

    public Jogador getJogadorAtual() {
        return jogadores.get(indiceJogadorAtual);
    }

    public int getRodadaAtual() {
        return rodadaAtual;
    }

    public int getLimiteRodadas() {
        return limiteRodadas;
    }

    public boolean isEncerrada() {
        return encerrada;
    }

    public int getUltimoValorDados() {
        return ultimoValorDados;
    }

    public Propriedade getPropriedadePendenteCompra() {
        return propriedadePendenteCompra;
    }

    public void setPropriedadePendenteCompra(Propriedade propriedadePendenteCompra) {
        this.propriedadePendenteCompra = propriedadePendenteCompra;
    }

    public CartaCommand sortearCarta() {
        if (baralho.isEmpty()) {
            return null;
        }
        CartaCommand carta = baralho.get(indiceBaralho);
        indiceBaralho = (indiceBaralho + 1) % baralho.size();
        return carta;
    }

    public void executarTurno() {
        if (encerrada) {
            return;
        }
        propriedadePendenteCompra = null;
        Jogador jogador = getJogadorAtual();

        if (!jogador.getEstado().podeJogarDados()) {
            String estadoAntes = jogador.getEstado().getNomeEstado();
            jogador.getEstado().processarTurno(jogador);
            notificar("TURNO_BLOQUEADO", jogador.getNome() + " não pode jogar os dados (estado: " + estadoAntes + ").");
            return;
        }

        int d1 = dado1.rolar();
        int d2 = dado2.rolar();
        ultimoValorDados = d1 + d2;
        notificar("DADOS", jogador.getNome() + " rolou " + d1 + " + " + d2 + " = " + ultimoValorDados + ".");

        int novaPosicao = jogador.getPosicao() + ultimoValorDados;
        boolean completouVolta = novaPosicao >= tabuleiro.getTamanho();
        int posicaoFinal = novaPosicao % tabuleiro.getTamanho();

        if (completouVolta) {
            double recompensa = tabuleiro.getRecompensaInicio();
            jogador.creditar(recompensa);
            notificar("VOLTA_COMPLETA", jogador.getNome() + " completou uma volta e recebeu R$ " + recompensa + ".");
        }

        jogador.setPosicao(posicaoFinal);
        Casa casaAtual = tabuleiro.getCasa(posicaoFinal);
        notificar("MOVIMENTO", jogador.getNome() + " avançou para a casa [" + posicaoFinal + "] " + casaAtual.getNome() + ".");
        casaAtual.aoParar(jogador, this);
    }

    public void moverJogadorPara(Jogador jogador, int posicaoDestino, boolean pagarBonusVolta) {
        int destino = Math.floorMod(posicaoDestino, tabuleiro.getTamanho());
        if (pagarBonusVolta && destino <= jogador.getPosicao()) {
            double recompensa = tabuleiro.getRecompensaInicio();
            jogador.creditar(recompensa);
            notificar("VOLTA_COMPLETA", jogador.getNome() + " passou pelo Início e recebeu R$ " + recompensa + ".");
        }
        jogador.setPosicao(destino);
        Casa casa = tabuleiro.getCasa(destino);
        notificar("MOVIMENTO", jogador.getNome() + " foi movido para [" + destino + "] " + casa.getNome() + ".");
        casa.aoParar(jogador, this);
    }

    public boolean comprarPropriedadePendente() {
        if (propriedadePendenteCompra == null) {
            return false;
        }
        Jogador jogador = getJogadorAtual();
        Propriedade propriedade = propriedadePendenteCompra;

        if (propriedade.temProprietario()) {
            propriedadePendenteCompra = null;
            return false;
        }

        if (jogador.debitar(propriedade.getValorCompra())) {
            propriedade.setProprietario(jogador);
            jogador.adicionarPropriedade(propriedade);
            propriedadePendenteCompra = null;
            notificar("COMPRA", jogador.getNome() + " comprou " + propriedade.getNome() + " por R$ " + propriedade.getValorCompra() + ".");
            return true;
        }

        notificar("SALDO_INSUFICIENTE", jogador.getNome() + " não possui saldo suficiente para comprar " + propriedade.getNome() + ".");
        return false;
    }

    public void recusarCompraPendente() {
        if (propriedadePendenteCompra != null) {
            notificar("COMPRA_RECUSADA", getJogadorAtual().getNome() + " decidiu não comprar " + propriedadePendenteCompra.getNome() + ".");
            propriedadePendenteCompra = null;
        }
    }

    public boolean melhorarPropriedade(Propriedade propriedade) {
        Jogador jogador = getJogadorAtual();
        if (!jogador.possuiPropriedade(propriedade)) {
            return false;
        }
        if (propriedade.melhorar()) {
            notificar("MELHORIA", jogador.getNome() + " melhorou " + propriedade.getNome() + " para o nível " + propriedade.getNivelMelhoria() + ".");
            return true;
        }
        return false;
    }

    public boolean venderPropriedadeParaBanco(Jogador jogador, Propriedade propriedade) {
        if (!jogador.possuiPropriedade(propriedade)) {
            return false;
        }
        double valorVenda = (propriedade.getValorCompra() + (propriedade.getNivelMelhoria() * propriedade.getCustoMelhoria())) * 0.5;
        jogador.removerPropriedade(propriedade);
        propriedade.removerProprietario();
        jogador.creditar(valorVenda);
        notificar("VENDA_BANCO", jogador.getNome() + " vendeu " + propriedade.getNome() + " ao banco por R$ " + valorVenda + ".");
        return true;
    }

    public boolean executarNegociacao(Negociacao negociacao) {
        if (negociacao.executar()) {
            notificar("NEGOCIACAO", "Negociação concluída entre " + negociacao.getProponente().getNome() + " e " + negociacao.getReceptor().getNome() + ".");
            return true;
        }
        notificar("NEGOCIACAO_INVALIDA", "Negociação recusada por falta de saldo, posse ou estado inválido.");
        return false;
    }

    public boolean tentarQuitarDividaAtual() {
        Jogador jogador = getJogadorAtual();
        if (jogador.tentarQuitarDivida()) {
            notificar("DIVIDA_QUITADA", jogador.getNome() + " quitou sua dívida e voltou ao estado LIVRE.");
            return true;
        }
        return false;
    }

    public void declararFalenciaAtual() {
        Jogador jogador = getJogadorAtual();
        jogador.declararFalencia();
        notificar("FALENCIA", jogador.getNome() + " declarou falência e foi eliminado da partida.");
        verificarEncerramento();
    }

    public void avancarTurno() {
        if (encerrada) {
            return;
        }
        propriedadePendenteCompra = null;
        verificarEncerramento();
        if (encerrada) {
            return;
        }

        int proximo = indiceJogadorAtual;
        do {
            proximo = (proximo + 1) % jogadores.size();
            if (proximo == 0) {
                rodadaAtual++;
                if (limiteRodadas > 0 && rodadaAtual > limiteRodadas) {
                    encerrarPartida();
                    return;
                }
            }
        } while (jogadores.get(proximo).isFalido() && proximo != indiceJogadorAtual);

        indiceJogadorAtual = proximo;
        verificarEncerramento();
    }

    private void verificarEncerramento() {
        long solventes = jogadores.stream().filter(j -> !j.isFalido()).count();
        if (solventes <= 1) {
            encerrarPartida();
        }
    }

    private void encerrarPartida() {
        if (!encerrada) {
            encerrada = true;
            Jogador vencedor = getVencedor();
            if (vencedor != null) {
                notificar("FIM_DE_JOGO", "Partida encerrada! Vencedor: " + vencedor.getNome() + " com patrimônio total de R$ " + vencedor.calcularPatrimonioTotal() + ".");
            }
        }
    }

    public Jogador getVencedor() {
        return jogadores.stream()
                .filter(j -> !j.isFalido())
                .max(Comparator.comparingDouble(Jogador::calcularPatrimonioTotal))
                .orElse(null);
    }
}
