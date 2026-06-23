package com.hamburgueria.dominio;

import com.hamburgueria.comportamento.IVisitor;

public class Acompanhamento implements IItemPedido {

    private String nome;
    private double preco;
    private int calorias;

    public Acompanhamento(String nome, double preco, int calorias) {
        this.nome = nome;
        this.preco = preco;
        this.calorias = calorias;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return nome;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public int getCalorias() {
        return calorias;
    }

    @Override
    public void aceitar(IVisitor visitor) {
        visitor.visitarAcompanhamento(this);
    }
}
