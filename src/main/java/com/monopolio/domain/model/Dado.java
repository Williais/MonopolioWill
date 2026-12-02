package main.java.com.monopolio.domain.model;

import java.util.Random;

public class Dado {
    private final Random random;
    private final int lados;

    public Dado() {
        this(6, new Random());
    }

    public Dado(int lados, Random random) {
        this.lados = lados;
        this.random = random;
    }

    public int rolar() {
        return random.nextInt(lados) + 1;
    }
}