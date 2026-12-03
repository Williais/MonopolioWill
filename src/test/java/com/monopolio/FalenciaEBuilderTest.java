package test.java.com.monopolio;

import main.java.com.monopolio.domain.builder.PartidaBuilder;
import main.java.com.monopolio.domain.builder.TabuleiroBuilder;
import main.java.com.monopolio.domain.casa.Propriedade;
import main.java.com.monopolio.domain.command.CartaCommand;
import main.java.com.monopolio.domain.command.CartaGanharDinheiro;
import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;
import main.java.com.monopolio.domain.strategy.AluguelTerreno;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FalenciaEBuilderTest {

    @Test
    void deveEncerrarPartidaQuandoRestarApenasUmJogadorSolvente() {
        Partida partida = new PartidaBuilder()
                .comSaldoInicial(500)
                .adicionarJogador("Ana", "Carro")
                .adicionarJogador("Bruno", "Chapéu")
                .embaralharOrdem(false)
                .build();

        Jogador ana = partida.getJogadores().get(0);
        Jogador bruno = partida.getJogadores().get(1);

        Propriedade prop = new Propriedade("Tambaú", 200, 50, 100, true, new AluguelTerreno());
        prop.setProprietario(ana);
        ana.adicionarPropriedade(prop);

        ana.registrarDivida(800, bruno);
        partida.declararFalenciaAtual();

        assertTrue(ana.isFalido());
        assertNull(prop.getProprietario());
        assertFalse(ana.possuiPropriedade(prop));
        assertEquals(1000, bruno.getSaldo());
        assertTrue(partida.isEncerrada());
        assertEquals(bruno, partida.getVencedor());
    }

    @Test
    void deveExecutarCartaCommandDeRecompensa() {
        Partida partida = new PartidaBuilder()
                .comSaldoInicial(1000)
                .adicionarJogador("Ana", "Carro")
                .adicionarJogador("Bruno", "Chapéu")
                .embaralharOrdem(false)
                .build();

        Jogador ana = partida.getJogadores().get(0);
        CartaCommand carta = new CartaGanharDinheiro("Bônus", 250);
        carta.executar(ana, partida);

        assertEquals(1250, ana.getSaldo());
    }

    @Test
    void deveValidarRegrasDosBuilders() {
        assertThrows(IllegalStateException.class, () ->
                new PartidaBuilder()
                        .adicionarJogador("Sozinho", "Carro")
                        .build()
        );

        assertThrows(IllegalStateException.class, () ->
                new TabuleiroBuilder()
                        .adicionarDescanso("Sem Início")
                        .adicionarDescanso("Casa 2")
                        .adicionarDescanso("Casa 3")
                        .adicionarDescanso("Casa 4")
                        .build()
        );
    }
}