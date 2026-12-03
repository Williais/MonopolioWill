package main.java.com.monopolio.domain.casa;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public abstract class Casa {
    private final String nome;

    public Casa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public double getRecompensaAoPassar() {
        return 0;
    }

    public abstract void aoParar(Jogador jogador, Partida partida);
}