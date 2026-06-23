package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

public class EstadoEmPreparo implements IEstadoPedido {

    @Override
    public String getNome() {
        return "Em Preparo";
    }

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new EstadoPronto());
    }

    @Override
    public boolean podeCancelar() {
        return false;
    }
}
