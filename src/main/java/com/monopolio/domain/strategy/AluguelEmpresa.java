package main.java.com.monopolio.domain.strategy;

import main.java.com.monopolio.domain.casa.Propriedade;

public class AluguelEmpresa implements CalculoAluguelStrategy {
    @Override
    public double calcular(Propriedade propriedade, int somaDados) {
        return propriedade.getAluguelBase() * somaDados;
    }
}