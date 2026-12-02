package main.java.com.monopolio.domain.command;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public class CartaPagarTaxa implements CartaCommand {
    private final String descricao;
    private final double valor;

    public CartaPagarTaxa(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public void executar(Jogador jogador, Partida partida) {
        if (jogador.debitar(valor)) {
            partida.notificar("SORTE_REVES", jogador.getNome() + " pagou R$ " + valor + " (" + descricao + ").");
        } else {
            jogador.registrarDivida(valor, null);
            partida.notificar("DIVIDA", jogador.getNome() + " não possui saldo para pagar R$ " + valor + " (" + descricao + ") e entrou em dívida.");
        }
    }
}