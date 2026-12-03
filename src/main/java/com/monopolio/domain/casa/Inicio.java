package main.java.com.monopolio.domain.casa;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public class Inicio extends Casa {
    private final double recompensaVolta;

    public Inicio(String nome, double recompensaVolta) {
        super(nome);
        this.recompensaVolta = recompensaVolta;
    }

    public double getRecompensaVolta() {
        return recompensaVolta;
    }

    public double getRecompensaAoPassar() {
        return recompensaVolta;
    }

    @Override
    public void aoParar(Jogador jogador, Partida partida) {
        partida.notificar("INICIO", jogador.getNome() + " parou na casa " + getNome() + ".");
    }
}