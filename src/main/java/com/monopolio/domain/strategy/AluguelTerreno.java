package main.java.com.monopolio.domain.strategy;

import main.java.com.monopolio.domain.casa.Propriedade;

public class AluguelTerreno implements CalculoAluguelStrategy {
    @Override
    public double calcular(Propriedade propriedade, int somaDados) {
        double aluguelBase = propriedade.getAluguelBase();
        int melhorias = propriedade.getNivelMelhoria();
        return aluguelBase * (1 + melhorias * 0.5);
    }
}