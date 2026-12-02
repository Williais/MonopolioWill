package main.java.com.monopolio.domain.model;

import main.java.com.monopolio.domain.casa.Propriedade;
import main.java.com.monopolio.domain.state.EstadoEmDivida;
import main.java.com.monopolio.domain.state.EstadoFalido;
import main.java.com.monopolio.domain.state.EstadoJogador;
import main.java.com.monopolio.domain.state.EstadoLivre;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Jogador {
    private final String nome;
    private final String personagem;
    private double saldo;
    private int posicao;
    private EstadoJogador estado;
    private final List<Propriedade> propriedades;
    private double dividaPendente;
    private Jogador credorAtual;

    public Jogador(String nome, String personagem, double saldoInicial) {
        this.nome = nome;
        this.personagem = personagem;
        this.saldo = saldoInicial;
        this.posicao = 0;
        this.estado = new EstadoLivre();
        this.propriedades = new ArrayList<>();
        this.dividaPendente = 0;
        this.credorAtual = null;
    }

    public String getNome() {
        return nome;
    }

    public String getPersonagem() {
        return personagem;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }

    public EstadoJogador getEstado() {
        return estado;
    }

    public void setEstado(EstadoJogador estado) {
        this.estado = estado;
    }

    public List<Propriedade> getPropriedades() {
        return Collections.unmodifiableList(propriedades);
    }

    public double getDividaPendente() {
        return dividaPendente;
    }

    public Jogador getCredorAtual() {
        return credorAtual;
    }

    public boolean isFalido() {
        return estado instanceof EstadoFalido;
    }

    public boolean isEmDivida() {
        return estado instanceof EstadoEmDivida;
    }

    public void creditar(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor de crédito não pode ser negativo.");
        }
        this.saldo += valor;
    }

    public boolean debitar(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor de débito não pode ser negativo.");
        }
        if (this.saldo >= valor) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public void registrarDivida(double valor, Jogador credor) {
        this.dividaPendente = valor;
        this.credorAtual = credor;
        this.estado = new EstadoEmDivida();
    }

    public boolean tentarQuitarDivida() {
        if (!isEmDivida()) {
            return true;
        }
        if (this.saldo >= this.dividaPendente) {
            this.saldo -= this.dividaPendente;
            if (this.credorAtual != null) {
                this.credorAtual.creditar(this.dividaPendente);
            }
            this.dividaPendente = 0;
            this.credorAtual = null;
            this.estado = new EstadoLivre();
            return true;
        }
        return false;
    }

    public void declararFalencia() {
        if (this.credorAtual != null && this.saldo > 0) {
            this.credorAtual.creditar(this.saldo);
        }
        this.saldo = 0;
        this.dividaPendente = 0;
        this.credorAtual = null;
        for (Propriedade propriedade : new ArrayList<>(this.propriedades)) {
            propriedade.removerProprietario();
        }
        this.propriedades.clear();
        this.estado = new EstadoFalido();
    }

    public void adicionarPropriedade(Propriedade propriedade) {
        if (!this.propriedades.contains(propriedade)) {
            this.propriedades.add(propriedade);
        }
    }

    public void removerPropriedade(Propriedade propriedade) {
        this.propriedades.remove(propriedade);
    }

    public boolean possuiPropriedade(Propriedade propriedade) {
        return this.propriedades.contains(propriedade);
    }

    public double calcularPatrimonioTotal() {
        double totalPropriedades = 0;
        for (Propriedade p : propriedades) {
            totalPropriedades += p.getValorCompra() + (p.getNivelMelhoria() * p.getCustoMelhoria());
        }
        return saldo + totalPropriedades;
    }
}