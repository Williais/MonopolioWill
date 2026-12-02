package main.java.com.monopolio.domain.model;

import main.java.com.monopolio.domain.casa.Casa;
import main.java.com.monopolio.domain.casa.Inicio;

import java.util.Collections;
import java.util.List;

public class Tabuleiro {
    private final List<Casa> casas;

    public Tabuleiro(List<Casa> casas) {
        this.casas = List.copyOf(casas);
    }

    public List<Casa> getCasas() {
        return Collections.unmodifiableList(casas);
    }

    public int getTamanho() {
        return casas.size();
    }

    public Casa getCasa(int posicao) {
        int indice = Math.floorMod(posicao, casas.size());
        return casas.get(indice);
    }

    public double getRecompensaInicio() {
        Casa primeira = casas.get(0);
        if (primeira instanceof Inicio inicio) {
            return inicio.getRecompensaVolta();
        }
        return 0;
    }
}