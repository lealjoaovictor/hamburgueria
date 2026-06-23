package com.hamburgueria.comportamento;

public interface IMediadorCozinha {

    void notificar(String origem, String evento);

    java.util.List<String> getEventos();
}
