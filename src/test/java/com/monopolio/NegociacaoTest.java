package test.java.com.monopolio;

import main.java.com.monopolio.domain.casa.Propriedade;
import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Negociacao;
import main.java.com.monopolio.domain.strategy.AluguelTerreno;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NegociacaoTest {

    @Test
    void deveExecutarNegociacaoValidaEntreDoisJogadores() {
        Jogador ana = new Jogador("Ana", "Carro", 1000);
        Jogador bruno = new Jogador("Bruno", "Chapéu", 1000);

        Propriedade propAna = new Propriedade("Centro", 200, 40, 80, true, new AluguelTerreno());
        propAna.setProprietario(ana);
        ana.adicionarPropriedade(propAna);

        Negociacao negociacao = new Negociacao(
                ana,
                bruno,
                List.of(propAna),
                List.of(),
                0,
                300
        );

        assertTrue(negociacao.executar());
        assertEquals(1300, ana.getSaldo());
        assertEquals(700, bruno.getSaldo());
        assertFalse(ana.possuiPropriedade(propAna));
        assertTrue(bruno.possuiPropriedade(propAna));
        assertEquals(bruno, propAna.getProprietario());
    }

    @Test
    void deveRecusarNegociacaoQuandoFaltarSaldoOuPosse() {
        Jogador ana = new Jogador("Ana", "Carro", 100);
        Jogador bruno = new Jogador("Bruno", "Chapéu", 50);

        Propriedade propSemDono = new Propriedade("Altiplano", 350, 100, 150, true, new AluguelTerreno());

        Negociacao negociacaoSemPosse = new Negociacao(
                ana,
                bruno,
                List.of(propSemDono),
                List.of(),
                0,
                10
        );
        assertFalse(negociacaoSemPosse.executar());

        Negociacao negociacaoSemSaldo = new Negociacao(
                ana,
                bruno,
                List.of(),
                List.of(),
                0,
                500
        );
        assertFalse(negociacaoSemSaldo.executar());
    }
}