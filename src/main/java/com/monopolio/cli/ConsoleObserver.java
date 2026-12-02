package main.java.com.monopolio.cli;

import main.java.com.monopolio.application.observer.EventoJogo;
import main.java.com.monopolio.application.observer.JogoObserver;

public class ConsoleObserver implements JogoObserver {
    @Override
    public void onEvento(EventoJogo evento) {
        System.out.println("[" + evento.getTipo() + "] " + evento.getMensagem());
    }
}