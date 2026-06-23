package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

public interface IEstadoPedido {

    String getNome();

    void avancar(Pedido pedido);

    boolean podeCancelar();
}
