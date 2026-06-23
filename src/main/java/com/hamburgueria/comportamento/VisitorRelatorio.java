package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Acompanhamento;
import com.hamburgueria.dominio.Bebida;
import com.hamburgueria.dominio.Hamburguer;

public class VisitorRelatorio implements IVisitor {

    private StringBuilder relatorio;

    public VisitorRelatorio() {
        this.relatorio = new StringBuilder();
    }

    @Override
    public void visitarHamburguer(Hamburguer hamburguer) {
        adicionar("Lanche: " + hamburguer.getDescricao());
    }

    @Override
    public void visitarBebida(Bebida bebida) {
        adicionar("Bebida: " + bebida.getDescricao());
    }

    @Override
    public void visitarAcompanhamento(Acompanhamento acompanhamento) {
        adicionar("Acompanhamento: " + acompanhamento.getDescricao());
    }

    @Override
    public void visitarIngredienteAdicional(String nome, double preco, int calorias) {
        adicionar("Adicional: " + nome);
    }

    private void adicionar(String linha) {
        if (relatorio.length() > 0) {
            relatorio.append("; ");
        }
        relatorio.append(linha);
    }

    public String getRelatorio() {
        return relatorio.toString();
    }
}
