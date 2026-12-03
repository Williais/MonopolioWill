package test.java.com.monopolio;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.state.EstadoPreso;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EstadoJogadorTest {

    @Test
    void jogadorPresoNaoPodeJogarDadosEVoltaALivreAposCumprirPena() {
        Jogador jogador = new Jogador("Carlos", "Navio", 1000);
        jogador.setEstado(new EstadoPreso(2));

        assertFalse(jogador.getEstado().podeJogarDados());
        assertTrue(jogador.getEstado().podeNegociar());

        jogador.getEstado().processarTurno(jogador);
        assertEquals("PRESO", jogador.getEstado().getNomeEstado());

        jogador.getEstado().processarTurno(jogador);
        assertEquals("LIVRE", jogador.getEstado().getNomeEstado());
        assertTrue(jogador.getEstado().podeJogarDados());
    }

    @Test
    void jogadorEmDividaPodeQuitarQuandoLevantarRecursos() {
        Jogador devedor = new Jogador("Carlos", "Navio", 50);
        Jogador credor = new Jogador("Diana", "Cão", 500);

        devedor.registrarDivida(200, credor);
        assertTrue(devedor.isEmDivida());
        assertFalse(devedor.tentarQuitarDivida());

        devedor.creditar(200);
        assertTrue(devedor.tentarQuitarDivida());
        assertEquals("LIVRE", devedor.getEstado().getNomeEstado());
        assertEquals(50, devedor.getSaldo());
        assertEquals(700, credor.getSaldo());
    }
}