package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

public abstract class ValidadorPedido {

    private ValidadorPedido proximo;

    public void setProximo(ValidadorPedido proximo) {
        this.proximo = proximo;
    }

    public String validar(Pedido pedido) {
        String resultado = verificar(pedido);
        if (resultado != null) {
            return resultado;
        }
        if (proximo != null) {
            return proximo.validar(pedido);
        }
        return null;
    }

    protected abstract String verificar(Pedido pedido);
}
