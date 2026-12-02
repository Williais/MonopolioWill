package main.java.com.monopolio.domain.builder;

import main.java.com.monopolio.domain.casa.*;
import main.java.com.monopolio.domain.model.Tabuleiro;
import main.java.com.monopolio.domain.strategy.AluguelEmpresa;
import main.java.com.monopolio.domain.strategy.AluguelTerreno;

import java.util.ArrayList;
import java.util.List;

public class TabuleiroBuilder {
    private final List<Casa> casas = new ArrayList<>();

    public TabuleiroBuilder adicionarInicio(String nome, double recompensaVolta) {
        casas.add(new Inicio(nome, recompensaVolta));
        return this;
    }

    public TabuleiroBuilder adicionarTerreno(String nome, double valorCompra, double aluguelBase, double custoMelhoria) {
        casas.add(new Propriedade(nome, valorCompra, aluguelBase, custoMelhoria, true, new AluguelTerreno()));
        return this;
    }

    public TabuleiroBuilder adicionarEmpresa(String nome, double valorCompra, double multiplicadorAluguel) {
        casas.add(new Propriedade(nome, valorCompra, multiplicadorAluguel, 0, false, new AluguelEmpresa()));
        return this;
    }

    public TabuleiroBuilder adicionarImposto(String nome, double valor) {
        casas.add(new Imposto(nome, valor));
        return this;
    }

    public TabuleiroBuilder adicionarPrisao(String nome, int rodadasPrisao) {
        casas.add(new Prisao(nome, rodadasPrisao));
        return this;
    }

    public TabuleiroBuilder adicionarDescanso(String nome) {
        casas.add(new Descanso(nome));
        return this;
    }

    public TabuleiroBuilder adicionarSorteReves(String nome) {
        casas.add(new SorteReves(nome));
        return this;
    }

    public Tabuleiro build() {
        if (casas.size() < 4) {
            throw new IllegalStateException("O tabuleiro deve possuir pelo menos 4 casas.");
        }
        if (!(casas.get(0) instanceof Inicio)) {
            throw new IllegalStateException("A primeira casa do tabuleiro deve ser do tipo Inicio.");
        }
        return new Tabuleiro(casas);
    }
}