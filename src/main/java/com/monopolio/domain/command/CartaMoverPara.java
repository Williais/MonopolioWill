package main.java.com.monopolio.domain.command;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;

public class CartaMoverPara implements CartaCommand {
    private final String descricao;
    private final int posicaoDestino;
    private final boolean pagarBonusVolta;

    public CartaMoverPara(String descricao, int posicaoDestino, boolean pagarBonusVolta) {
        this.descricao = descricao;
        this.posicaoDestino = posicaoDestino;
        this.pagarBonusVolta = pagarBonusVolta;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public void executar(Jogador jogador, Partida partida) {
        partida.notificar("SORTE_REVES", jogador.getNome() + " ativou a carta: " + descricao);
        partida.moverJogadorPara(jogador, posicaoDestino, pagarBonusVolta);
    }
}