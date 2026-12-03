package test.java.com.monopolio;

import main.java.com.monopolio.domain.builder.PartidaBuilder;
import main.java.com.monopolio.domain.builder.TabuleiroBuilder;
import main.java.com.monopolio.domain.model.Dado;
import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;
import main.java.com.monopolio.domain.model.Tabuleiro;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MovimentacaoTest {

    private static class DadoFixo extends Dado {
        private final int valor;

        public DadoFixo(int valor) {
            this.valor = valor;
        }

        @Override
        public int rolar() {
            return valor;
        }
    }

    @Test
    void deveAvancarJogadorConformeSomaDosDados() {
        Tabuleiro tabuleiro = new TabuleiroBuilder()
                .adicionarInicio("Início", 200)
                .adicionarDescanso("Casa 1")
                .adicionarDescanso("Casa 2")
                .adicionarDescanso("Casa 3")
                .adicionarDescanso("Casa 4")
                .build();

        Partida partida = new PartidaBuilder()
                .comTabuleiro(tabuleiro)
                .comSaldoInicial(1000)
                .adicionarJogador("Ana", "Carro")
                .adicionarJogador("Bruno", "Chapéu")
                .comDados(new DadoFixo(2), new DadoFixo(1))
                .embaralharOrdem(false)
                .build();

        partida.executarTurno();

        Jogador ana = partida.getJogadores().get(0);
        assertEquals(3, ana.getPosicao());
        assertEquals(1000, ana.getSaldo());
    }

    @Test
    void devePagarBonusAoCompletarVoltaNoTabuleiro() {
        Tabuleiro tabuleiro = new TabuleiroBuilder()
                .adicionarInicio("Início", 200)
                .adicionarDescanso("Casa 1")
                .adicionarDescanso("Casa 2")
                .adicionarDescanso("Casa 3")
                .build();

        Partida partida = new PartidaBuilder()
                .comTabuleiro(tabuleiro)
                .comSaldoInicial(1000)
                .adicionarJogador("Ana", "Carro")
                .adicionarJogador("Bruno", "Chapéu")
                .comDados(new DadoFixo(3), new DadoFixo(2))
                .embaralharOrdem(false)
                .build();

        partida.executarTurno();

        Jogador ana = partida.getJogadores().get(0);
        assertEquals(1, ana.getPosicao());
        assertEquals(1200, ana.getSaldo());
    }
}