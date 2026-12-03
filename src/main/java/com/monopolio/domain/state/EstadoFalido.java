package main.java.com.monopolio.domain.state;

import main.java.com.monopolio.domain.model.Jogador;

public class EstadoFalido implements EstadoJogador {
    @Override
    public boolean podeJogarDados() {
        return false;
    }

    @Override
    public boolean podeMovimentar() {
        return false;
    }

    @Override
    public boolean podeNegociar() {
        return false;
    }

    @Override
    public String getNomeEstado() {
        return "FALIDO";
    }

    @Override
    public void processarTurno(Jogador jogador) {
    }

    @Override
    public boolean isFalido() {
        return true;
    }
}