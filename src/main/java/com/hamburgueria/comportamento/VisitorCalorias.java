package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Acompanhamento;
import com.hamburgueria.dominio.Bebida;
import com.hamburgueria.dominio.Hamburguer;

public class VisitorCalorias implements IVisitor {

    private int total;

    public VisitorCalorias() {
        this.total = 0;
    }

    @Override
    public void visitarHamburguer(Hamburguer hamburguer) {
        this.total = this.total + hamburguer.getCalorias();
    }

    @Override
    public void visitarBebida(Bebida bebida) {
        this.total = this.total + bebida.getCalorias();
    }

    @Override
    public void visitarAcompanhamento(Acompanhamento acompanhamento) {
        this.total = this.total + acompanhamento.getCalorias();
    }

    @Override
    public void visitarIngredienteAdicional(String nome, double preco, int calorias) {
        this.total = this.total + calorias;
    }

    public int getTotal() {
        return total;
    }
}
