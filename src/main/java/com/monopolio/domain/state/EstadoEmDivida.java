package main.java.com.monopolio.domain.state;

import main.java.com.monopolio.domain.model.Jogador;

public class EstadoEmDivida implements EstadoJogador {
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
        return true;
    }

    @Override
    public String getNomeEstado() {
        return "EM_DIVIDA";
    }

    @Override
    public void processarTurno(Jogador jogador) {
    }

    @Override
    public boolean isEmDivida() {
        return true;
    }
}