package com.hamburgueria.estrutura;

import com.hamburgueria.dominio.IItemPedido;

public class ComCheddarExtra extends IngredienteDecorator {

    public ComCheddarExtra(IItemPedido item) {
        super(item);
    }

    @Override
    protected String getNomeAdicional() {
        return "Cheddar Extra";
    }

    @Override
    protected double getPrecoAdicional() {
        return 3.5;
    }

    @Override
    protected int getCaloriasAdicional() {
        return 90;
    }

    @Override
    public String getDescricao() {
        return item.getDescricao() + " + Cheddar Extra";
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
