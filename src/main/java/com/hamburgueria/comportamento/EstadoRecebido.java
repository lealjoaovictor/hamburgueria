package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

public class EstadoRecebido implements IEstadoPedido {

    @Override
    public String getNome() {
        return "Recebido";
    }

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new EstadoEmPreparo());
    }

    @Override
    public boolean podeCancelar() {
        return true;
    }
}
