package test.java.com.monopolio;

import main.java.com.monopolio.domain.casa.Propriedade;
import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.strategy.AluguelEmpresa;
import main.java.com.monopolio.domain.strategy.AluguelTerreno;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AluguelStrategyTest {

    @Test
    void deveCalcularAluguelDeTerrenoComESemMelhorias() {
        Jogador dono = new Jogador("Ana", "Carro", 1000);
        Propriedade terreno = new Propriedade("Avenida Brasil", 200, 100, 50, true, new AluguelTerreno());
        terreno.setProprietario(dono);

        assertEquals(100, terreno.calcularAluguel(7));

        assertTrue(terreno.melhorar());
        assertEquals(150, terreno.calcularAluguel(7));

        assertTrue(terreno.melhorar());
        assertEquals(200, terreno.calcularAluguel(7));
    }

    @Test
    void deveCalcularAluguelDeEmpresaMultiplicandoPelosDados() {
        Propriedade empresa = new Propriedade("Companhia de Energia", 200, 15, 0, false, new AluguelEmpresa());

        assertEquals(120, empresa.calcularAluguel(8));
        assertEquals(45, empresa.calcularAluguel(3));
    }
}