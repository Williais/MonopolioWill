package main.java.com.monopolio.domain.command;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public interface CartaCommand {
    String getDescricao();
    void executar(Jogador jogador, Partida partida);
}