package main.java.com.monopolio.domain.builder;

import main.java.com.monopolio.domain.model.Tabuleiro;

public class TabuleiroPadraoDirector {
    public Tabuleiro construirTabuleiroPadrao() {
        return new TabuleiroBuilder()
                .adicionarInicio("Ponto de Partida", 200)
                .adicionarTerreno("Centro João Pessoa", 120, 30, 60)
                .adicionarTerreno("Avenida Rui Carneiro", 150, 40, 75)
                .adicionarSorteReves("Sorte ou Azar")
                .adicionarEmpresa("Energisa", 200, 15)
                .adicionarTerreno("Jardim Oceania", 180, 50, 90)
                .adicionarImposto("Imposto de Renda", 150)
                .adicionarTerreno("Praia do Cabo Branco", 220, 60, 110)
                .adicionarDescanso("Feriado / Descanso")
                .adicionarTerreno("Bairro Tambaú", 240, 65, 120)
                .adicionarEmpresa("Cagepa", 200, 15)
                .adicionarSorteReves("Sorte ou Azar")
                .adicionarTerreno("Bairro Manaíra", 260, 70, 130)
                .adicionarPrisao("Prisão", 2)
                .adicionarTerreno("Avenida Epitácio Pessoa", 300, 85, 150)
                .adicionarTerreno("Bairro Altiplano", 350, 100, 175)
                .build();
    }
}