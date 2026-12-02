package main.java.com.monopolio.domain.command;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public class CartaGanharDinheiro implements CartaCommand {
    private final String descricao;
    private final double valor;

    public CartaGanharDinheiro(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public void executar(Jogador jogador, Partida partida) {
        jogador.creditar(valor);
        partida.notificar("SORTE_REVES", jogador.getNome() + " recebeu R$ " + valor + " (" + descricao + ").");
    }
}