package main.java.com.monopolio.domain.casa;

import main.java.com.monopolio.domain.model.Jogador;
import main.java.com.monopolio.domain.model.Partida;
import main.java.com.monopolio.domain.strategy.CalculoAluguelStrategy;

public class Propriedade extends Casa {
    private final double valorCompra;
    private final double aluguelBase;
    private final double custoMelhoria;
    private final boolean permiteMelhoria;
    private final int maxMelhorias;
    private final CalculoAluguelStrategy aluguelStrategy;
    private int nivelMelhoria;
    private Jogador proprietario;

    public Propriedade(
            String nome,
            double valorCompra,
            double aluguelBase,
            double custoMelhoria,
            boolean permiteMelhoria,
            CalculoAluguelStrategy aluguelStrategy
    ) {
        super(nome);
        this.valorCompra = valorCompra;
        this.aluguelBase = aluguelBase;
        this.custoMelhoria = custoMelhoria;
        this.permiteMelhoria = permiteMelhoria;
        this.maxMelhorias = 3;
        this.aluguelStrategy = aluguelStrategy;
        this.nivelMelhoria = 0;
        this.proprietario = null;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public double getAluguelBase() {
        return aluguelBase;
    }

    public double getCustoMelhoria() {
        return custoMelhoria;
    }

    public boolean isPermiteMelhoria() {
        return permiteMelhoria;
    }

    public int getNivelMelhoria() {
        return nivelMelhoria;
    }

    public int getMaxMelhorias() {
        return maxMelhorias;
    }

    public Jogador getProprietario() {
        return proprietario;
    }

    public boolean temProprietario() {
        return proprietario != null;
    }

    public void setProprietario(Jogador proprietario) {
        this.proprietario = proprietario;
    }

    public void removerProprietario() {
        this.proprietario = null;
        this.nivelMelhoria = 0;
    }

    public double calcularAluguel(int somaDados) {
        return aluguelStrategy.calcular(this, somaDados);
    }

    public boolean podeMelhorar() {
        return permiteMelhoria && nivelMelhoria < maxMelhorias;
    }

    public boolean melhorar() {
        if (!podeMelhorar() || proprietario == null) {
            return false;
        }
        if (proprietario.debitar(custoMelhoria)) {
            nivelMelhoria++;
            return true;
        }
        return false;
    }

    @Override
    public void aoParar(Jogador jogador, Partida partida) {
        if (!temProprietario()) {
            partida.setPropriedadePendenteCompra(this);
            partida.notificar("PROPRIEDADE_DISPONIVEL", getNome() + " está disponível para compra por R$ " + valorCompra + ".");
            return;
        }

        if (proprietario.equals(jogador)) {
            partida.notificar("PROPRIEDADE_PROPRIA", jogador.getNome() + " parou em sua própria propriedade: " + getNome() + ".");
            return;
        }

        double aluguel = calcularAluguel(partida.getUltimoValorDados());
        if (jogador.debitar(aluguel)) {
            proprietario.creditar(aluguel);
            partida.notificar("ALUGUEL", jogador.getNome() + " pagou R$ " + aluguel + " de aluguel para " + proprietario.getNome() + " em " + getNome() + ".");
        } else {
            jogador.registrarDivida(aluguel, proprietario);
            partida.notificar("DIVIDA", jogador.getNome() + " não possui saldo para pagar R$ " + aluguel + " de aluguel para " + proprietario.getNome() + " e entrou em dívida.");
        }
    }
}