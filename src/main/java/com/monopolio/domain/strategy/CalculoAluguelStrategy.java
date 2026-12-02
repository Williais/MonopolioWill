package main.java.com.monopolio.domain.strategy;

import main.java.com.monopolio.domain.casa.Propriedade;

public interface CalculoAluguelStrategy {
    double calcular(Propriedade propriedade, int somaDados);
}