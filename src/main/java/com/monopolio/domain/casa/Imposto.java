package main.java.com.monopolio.domain.casa;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public class Imposto extends Casa {
    private final double valor;

    public Imposto(String nome, double valor) {
        super(nome);
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public void aoParar(Jogador jogador, Partida partida) {
        if (jogador.debitar(valor)) {
            partida.notificar("IMPOSTO", jogador.getNome() + " pagou R$ " + valor + " em " + getNome() + ".");
        } else {
            jogador.registrarDivida(valor, null);
            partida.notificar("DIVIDA", jogador.getNome() + " não possui saldo para pagar R$ " + valor + " de imposto e entrou em dívida.");
        }
    }
}