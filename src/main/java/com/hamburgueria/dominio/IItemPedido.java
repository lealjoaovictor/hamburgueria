package com.hamburgueria.dominio;

import com.hamburgueria.comportamento.IVisitor;

public interface IItemPedido {

    String getDescricao();

    double getPreco();

    int getCalorias();

    void aceitar(IVisitor visitor);
}
