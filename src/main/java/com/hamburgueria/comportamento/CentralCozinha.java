package com.hamburgueria.comportamento;

import java.util.ArrayList;
import java.util.List;

public class CentralCozinha implements IMediadorCozinha {

    private List<String> eventos;

    public CentralCozinha() {
        this.eventos = new ArrayList<>();
    }

    @Override
    public void notificar(String origem, String evento) {
        eventos.add(origem + " -> " + evento);
    }

    @Override
    public List<String> getEventos() {
        return eventos;
    }
}
