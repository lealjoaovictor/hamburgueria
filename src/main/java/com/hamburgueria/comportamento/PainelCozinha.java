package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

import java.util.ArrayList;
import java.util.List;

public class PainelCozinha implements IObservadorPedido {

    private List<String> notificacoes;

    public PainelCozinha() {
        this.notificacoes = new ArrayList<>();
    }

    @Override
    public void atualizar(Pedido pedido) {
        notificacoes.add("Cozinha: pedido " + pedido.getNumero() + " agora esta " + pedido.getEstado().getNome());
    }

    public List<String> getNotificacoes() {
        return notificacoes;
    }
}
