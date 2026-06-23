package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

public class ValidadorItens extends ValidadorPedido {

    @Override
    protected String verificar(Pedido pedido) {
        if (pedido.getItens().isEmpty()) {
            return "Pedido sem itens";
        }
        return null;
    }
}
