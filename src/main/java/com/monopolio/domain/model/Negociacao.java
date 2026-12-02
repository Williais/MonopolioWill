package main.java.com.monopolio.domain.model;

import main.java.com.monopolio.domain.casa.Propriedade;

import java.util.List;

public class Negociacao {
    private final Jogador proponente;
    private final Jogador receptor;
    private final List<Propriedade> propriedadesOferecidas;
    private final List<Propriedade> propriedadesSolicitadas;
    private final double valorOferecido;
    private final double valorSolicitado;

    public Negociacao(
            Jogador proponente,
            Jogador receptor,
            List<Propriedade> propriedadesOferecidas,
            List<Propriedade> propriedadesSolicitadas,
            double valorOferecido,
            double valorSolicitado
    ) {
        this.proponente = proponente;
        this.receptor = receptor;
        this.propriedadesOferecidas = propriedadesOferecidas == null ? List.of() : List.copyOf(propriedadesOferecidas);
        this.propriedadesSolicitadas = propriedadesSolicitadas == null ? List.of() : List.copyOf(propriedadesSolicitadas);
        this.valorOferecido = valorOferecido;
        this.valorSolicitado = valorSolicitado;
    }

    public Jogador getProponente() {
        return proponente;
    }

    public Jogador getReceptor() {
        return receptor;
    }

    public boolean validar() {
        if (proponente == null || receptor == null || proponente.equals(receptor)) {
            return false;
        }
        if (!proponente.getEstado().podeNegociar() || !receptor.getEstado().podeNegociar()) {
            return false;
        }
        if (valorOferecido < 0 || valorSolicitado < 0) {
            return false;
        }
        if (proponente.getSaldo() < valorOferecido || receptor.getSaldo() < valorSolicitado) {
            return false;
        }
        for (Propriedade p : propriedadesOferecidas) {
            if (!proponente.possuiPropriedade(p)) {
                return false;
            }
        }
        for (Propriedade p : propriedadesSolicitadas) {
            if (!receptor.possuiPropriedade(p)) {
                return false;
            }
        }
        return true;
    }

    public boolean executar() {
        if (!validar()) {
            return false;
        }
        if (valorOferecido > 0) {
            proponente.debitar(valorOferecido);
            receptor.creditar(valorOferecido);
        }
        if (valorSolicitado > 0) {
            receptor.debitar(valorSolicitado);
            proponente.creditar(valorSolicitado);
        }
        for (Propriedade p : propriedadesOferecidas) {
            proponente.removerPropriedade(p);
            receptor.adicionarPropriedade(p);
            p.setProprietario(receptor);
        }
        for (Propriedade p : propriedadesSolicitadas) {
            receptor.removerPropriedade(p);
            proponente.adicionarPropriedade(p);
            p.setProprietario(proponente);
        }
        return true;
    }
}