package main.java.com.monopolio.domain.casa;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public class Descanso extends Casa {
    public Descanso(String nome) {
        super(nome);
    }

    @Override
    public void aoParar(Jogador jogador, Partida partida) {
        partida.notificar("DESCANSO", jogador.getNome() + " parou em " + getNome() + ". Nenhum efeito financeiro.");
    }
}