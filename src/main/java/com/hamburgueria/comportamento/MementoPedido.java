package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.IItemPedido;

import java.util.List;

public class MementoPedido {

    private List<IItemPedido> itens;
    private String nomeEstado;

    public MementoPedido(List<IItemPedido> itens, String nomeEstado) {
        this.itens = itens;
        this.nomeEstado = nomeEstado;
    }

    public List<IItemPedido> getItens() {
        return itens;
    }

    public String getNomeEstado() {
        return nomeEstado;
    }
}
