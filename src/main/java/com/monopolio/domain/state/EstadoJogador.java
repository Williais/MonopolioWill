package main.java.com.monopolio.domain.state;

import main.java.com.monopolio.domain.model.Jogador;

public interface EstadoJogador {
    boolean podeJogarDados();
    boolean podeMovimentar();
    boolean podeNegociar();
    String getNomeEstado();
    void processarTurno(Jogador jogador);
}