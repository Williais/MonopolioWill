package main.java.com.monopolio.domain.casa;

import main.java.com.monopolio.domain.command.CartaCommand;
import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public class SorteReves extends Casa {
    public SorteReves(String nome) {
        super(nome);
    }

    @Override
    public void aoParar(Jogador jogador, Partida partida) {
        CartaCommand carta = partida.sortearCarta();
        if (carta != null) {
            carta.executar(jogador, partida);
        }
    }
}