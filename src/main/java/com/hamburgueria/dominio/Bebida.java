package com.hamburgueria.dominio;

import com.hamburgueria.comportamento.IVisitor;

public class Bebida implements IItemPedido {

    private String nome;
    private double preco;
    private int calorias;
    private int volumeMl;

    public Bebida(String nome, double preco, int calorias, int volumeMl) {
        this.nome = nome;
        this.preco = preco;
        this.calorias = calorias;
        this.volumeMl = volumeMl;
    }

    public String getNome() {
        return nome;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    @Override
    public String getDescricao() {
        return nome + " (" + volumeMl + "ml)";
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
        visitor.visitarBebida(this);
    }
}
