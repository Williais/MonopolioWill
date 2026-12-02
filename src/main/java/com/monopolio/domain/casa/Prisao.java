package main.java.com.monopolio.domain.casa;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;
import main.java.com.monopolio.domain.state.EstadoPreso;

public class Prisao extends Casa {
    private final int rodadasPrisao;

    public Prisao(String nome, int rodadasPrisao) {
        super(nome);
        this.rodadasPrisao = rodadasPrisao;
    }

    public int getRodadasPrisao() {
        return rodadasPrisao;
    }

    @Override
    public void aoParar(Jogador jogador, Partida partida) {
        jogador.setEstado(new EstadoPreso(rodadasPrisao));
        partida.notificar("PRISAO", jogador.getNome() + " foi para a " + getNome() + " por " + rodadasPrisao + " rodada(s).");
    }
}