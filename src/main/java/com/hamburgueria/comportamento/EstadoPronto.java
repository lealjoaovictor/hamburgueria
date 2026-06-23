package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

public class EstadoPronto implements IEstadoPedido {

    @Override
    public String getNome() {
        return "Pronto";
    }

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new EstadoEntregue());
    }

    @Override
    public boolean podeCancelar() {
        return false;
    }
}
