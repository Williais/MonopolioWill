package main.java.com.monopolio.domain.state;

import main.java.com.monopolio.domain.model.Jogador;

public class EstadoPreso implements EstadoJogador {
    private int rodadasRestantes;

    public EstadoPreso(int rodadasRestantes) {
        this.rodadasRestantes = rodadasRestantes;
    }

    public int getRodadasRestantes() {
        return rodadasRestantes;
    }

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
        return "PRESO";
    }

    @Override
    public void processarTurno(Jogador jogador) {
        rodadasRestantes--;
        if (rodadasRestantes <= 0) {
            jogador.setEstado(new EstadoLivre());
        }
    }
}