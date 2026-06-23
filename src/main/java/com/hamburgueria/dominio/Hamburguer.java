package com.hamburgueria.dominio;

import com.hamburgueria.comportamento.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class Hamburguer implements IItemPedido, Cloneable {

    private String nome;
    private double precoBase;
    private List<Ingrediente> ingredientes;

    public Hamburguer(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
        this.ingredientes = new ArrayList<>();
    }

    public void adicionarIngrediente(Ingrediente ingrediente) {
        this.ingredientes.add(ingrediente);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public List<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    @Override
    public String getDescricao() {
        StringBuilder sb = new StringBuilder(nome);
        for (Ingrediente i : ingredientes) {
            sb.append(" + ").append(i.getNome());
        }
        return sb.toString();
    }

    @Override
    public double getPreco() {
        double total = precoBase;
        for (Ingrediente i : ingredientes) {
            total = total + i.getPreco();
        }
        return total;
    }

    @Override
    public int getCalorias() {
        int total = 0;
        for (Ingrediente i : ingredientes) {
            total = total + i.getCalorias();
        }
        return total;
    }

    @Override
    public void aceitar(IVisitor visitor) {
        visitor.visitarHamburguer(this);
    }

    @Override
    public Hamburguer clone() {
        Hamburguer copia = new Hamburguer(this.nome, this.precoBase);
        copia.ingredientes = new ArrayList<>(this.ingredientes);
        return copia;
    }
}
