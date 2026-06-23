package com.hamburgueria.estrutura;

import com.hamburgueria.dominio.IItemPedido;

public class ComBacon extends IngredienteDecorator {

    public ComBacon(IItemPedido item) {
        super(item);
    }

    @Override
    protected String getNomeAdicional() {
        return "Bacon";
    }

    @Override
    protected double getPrecoAdicional() {
        return 4.0;
    }

    @Override
    protected int getCaloriasAdicional() {
        return 120;
    }

    @Override
    public String getDescricao() {
        return item.getDescricao() + " + Bacon";
    }

    @Override
    public double getPreco() {
        return item.getPreco() + getPrecoAdicional();
    }

    @Override
    public int getCalorias() {
        return item.getCalorias() + getCaloriasAdicional();
    }
}
