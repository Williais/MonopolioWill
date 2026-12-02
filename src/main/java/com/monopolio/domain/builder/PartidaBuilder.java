package main.java.com.monopolio.domain.builder;

import main.java.com.monopolio.domain.command.CartaCommand;
import main.java.com.monopolio.domain.command.CartaGanharDinheiro;
import main.java.com.monopolio.domain.command.CartaMoverPara;
import main.java.com.monopolio.domain.command.CartaPagarTaxa;
import main.java.com.monopolio.domain.model.Dado;
import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;
import main.java.com.monopolio.domain.model.Tabuleiro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PartidaBuilder {
    private Tabuleiro tabuleiro;
    private double saldoInicial = 1500;
    private final List<Jogador> jogadores = new ArrayList<>();
    private Dado dado1 = new Dado();
    private Dado dado2 = new Dado();
    private final List<CartaCommand> baralho = new ArrayList<>();
    private int limiteRodadas = 0;
    private boolean embaralharOrdem = true;

    public PartidaBuilder comTabuleiro(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
        return this;
    }

    public PartidaBuilder comSaldoInicial(double saldoInicial) {
        if (saldoInicial <= 0) {
            throw new IllegalArgumentException("Saldo inicial deve ser positivo.");
        }
        this.saldoInicial = saldoInicial;
        return this;
    }

    public PartidaBuilder adicionarJogador(String nome, String personagem) {
        jogadores.add(new Jogador(nome, personagem, saldoInicial));
        return this;
    }

    public PartidaBuilder comDados(Dado dado1, Dado dado2) {
        this.dado1 = dado1;
        this.dado2 = dado2;
        return this;
    }

    public PartidaBuilder comBaralho(List<CartaCommand> cartas) {
        this.baralho.clear();
        this.baralho.addAll(cartas);
        return this;
    }

    public PartidaBuilder comBaralhoPadrao() {
        this.baralho.clear();
        this.baralho.add(new CartaGanharDinheiro("Restituição de imposto", 150));
        this.baralho.add(new CartaGanharDinheiro("Prêmio de inovação", 200));
        this.baralho.add(new CartaPagarTaxa("Multa de trânsito", 100));
        this.baralho.add(new CartaPagarTaxa("Manutenção de imóveis", 120));
        this.baralho.add(new CartaMoverPara("Avance até o Ponto de Partida", 0, true));
        this.baralho.add(new CartaMoverPara("Vá direto para a Prisão", 13, false));
        return this;
    }

    public PartidaBuilder comLimiteRodadas(int limiteRodadas) {
        this.limiteRodadas = limiteRodadas;
        return this;
    }

    public PartidaBuilder embaralharOrdem(boolean embaralharOrdem) {
        this.embaralharOrdem = embaralharOrdem;
        return this;
    }

    public Partida build() {
        if (jogadores.size() < 2) {
            throw new IllegalStateException("A partida exige no mínimo 2 jogadores.");
        }
        if (tabuleiro == null) {
            tabuleiro = new TabuleiroPadraoDirector().construirTabuleiroPadrao();
        }
        if (baralho.isEmpty()) {
            comBaralhoPadrao();
        }
        List<Jogador> ordemJogadores = new ArrayList<>(jogadores);
        if (embaralharOrdem) {
            Collections.shuffle(ordemJogadores);
        }
        return new Partida(tabuleiro, ordemJogadores, dado1, dado2, baralho, limiteRodadas);
    }
}