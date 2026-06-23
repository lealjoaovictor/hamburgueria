package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

import java.util.ArrayList;
import java.util.List;

public class AppCliente implements IObservadorPedido {

    private List<String> notificacoes;

    public AppCliente() {
        this.notificacoes = new ArrayList<>();
    }

    @Override
    public void atualizar(Pedido pedido) {
        notificacoes.add("Seu pedido " + pedido.getNumero() + ": " + pedido.getEstado().getNome());
    }

    public List<String> getNotificacoes() {
        return notificacoes;
    }
}
