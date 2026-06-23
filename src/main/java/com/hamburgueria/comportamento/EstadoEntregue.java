package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

public class EstadoEntregue implements IEstadoPedido {

    @Override
    public String getNome() {
        return "Entregue";
    }

    @Override
    public void avancar(Pedido pedido) {
    }

    @Override
    public boolean podeCancelar() {
        return false;
    }
}
