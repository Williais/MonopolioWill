package main.java.com.monopolio.application.observer;

public class EventoJogo {
    private final String tipo;
    private final String mensagem;

    public EventoJogo(String tipo, String mensagem) {
        this.tipo = tipo;
        this.mensagem = mensagem;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMensagem() {
        return mensagem;
    }
}