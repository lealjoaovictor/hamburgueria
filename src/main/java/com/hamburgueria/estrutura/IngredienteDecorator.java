package com.hamburgueria.estrutura;

import com.hamburgueria.comportamento.IVisitor;
import com.hamburgueria.dominio.IItemPedido;

public abstract class IngredienteDecorator implements IItemPedido {

    protected IItemPedido item;

    public IngredienteDecorator(IItemPedido item) {
        this.item = item;
    }

    protected abstract String getNomeAdicional();

    protected abstract double getPrecoAdicional();

    protected abstract int getCaloriasAdicional();

    @Override
    public void aceitar(IVisitor visitor) {
        item.aceitar(visitor);
        visitor.visitarIngredienteAdicional(getNomeAdicional(), getPrecoAdicional(), getCaloriasAdicional());
    }
}
