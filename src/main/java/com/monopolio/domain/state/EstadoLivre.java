package main.java.com.monopolio.domain.state;

import main.java.com.monopolio.domain.model.Jogador;

public class EstadoLivre implements EstadoJogador {
    @Override
    public boolean podeJogarDados() {
        return true;
    }

    @Override
    public boolean podeMovimentar() {
        return true;
    }

    @Override
    public boolean podeNegociar() {
        return true;
    }

    @Override
    public String getNomeEstado() {
        return "LIVRE";
    }

    @Override
    public void processarTurno(Jogador jogador) {
    }
}