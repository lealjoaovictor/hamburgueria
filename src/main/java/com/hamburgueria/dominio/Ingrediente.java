package com.hamburgueria.dominio;

public class Ingrediente {

    private String nome;
    private double preco;
    private int calorias;

    public Ingrediente(String nome, double preco, int calorias) {
        this.nome = nome;
        this.preco = preco;
        this.calorias = calorias;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getCalorias() {
        return calorias;
    }
}
