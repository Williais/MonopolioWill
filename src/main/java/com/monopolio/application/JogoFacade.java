package main.java.com.monopolio.application;

import main.java.com.monopolio.application.observer.JogoObserver;
import main.java.com.monopolio.domain.casa.Propriedade;
import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Negociacao;
import main.java.com.monopolio.domain.model.Partida;

import java.util.List;

public class JogoFacade {
    private final Partida partida;

    public JogoFacade(Partida partida) {
        this.partida = partida;
    }

    public void registrarObserver(JogoObserver observer) {
        partida.adicionarObserver(observer);
    }

    public Partida getPartida() {
        return partida;
    }

    public Jogador getJogadorAtual() {
        return partida.getJogadorAtual();
    }

    public List<Jogador> getJogadores() {
        return partida.getJogadores();
    }

    public int getRodadaAtual() {
        return partida.getRodadaAtual();
    }

    public boolean isEncerrada() {
        return partida.isEncerrada();
    }

    public void executarTurno() {
        partida.executarTurno();
    }

    public boolean temPropriedadePendenteCompra() {
        return partida.getPropriedadePendenteCompra() != null;
    }

    public Propriedade getPropriedadePendenteCompra() {
        return partida.getPropriedadePendenteCompra();
    }

    public boolean comprarPropriedadePendente() {
        return partida.comprarPropriedadePendente();
    }

    public void recusarCompraPendente() {
        partida.recusarCompraPendente();
    }

    public boolean melhorarPropriedade(Propriedade propriedade) {
        return partida.melhorarPropriedade(propriedade);
    }

    public boolean venderPropriedadeParaBanco(Jogador jogador, Propriedade propriedade) {
        return partida.venderPropriedadeParaBanco(jogador, propriedade);
    }

    public boolean proporNegociacao(
            Jogador proponente,
            Jogador receptor,
            List<Propriedade> oferecidas,
            List<Propriedade> solicitadas,
            double valorOferecido,
            double valorSolicitado
    ) {
        Negociacao negociacao = new Negociacao(
                proponente,
                receptor,
                oferecidas,
                solicitadas,
                valorOferecido,
                valorSolicitado
        );
        return partida.executarNegociacao(negociacao);
    }

    public boolean tentarQuitarDividaAtual() {
        return partida.tentarQuitarDividaAtual();
    }

    public void declararFalenciaAtual() {
        partida.declararFalenciaAtual();
    }

    public void avancarTurno() {
        partida.avancarTurno();
    }

    public Jogador getVencedor() {
        return partida.getVencedor();
    }
}