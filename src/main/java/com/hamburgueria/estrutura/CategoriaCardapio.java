package com.hamburgueria.estrutura;

import com.hamburgueria.comportamento.IVisitor;
import com.hamburgueria.dominio.IItemPedido;

import java.util.ArrayList;
import java.util.List;

public class CategoriaCardapio implements IItemPedido {

    private String nome;
    private List<IItemPedido> itens;

    public CategoriaCardapio(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public void adicionar(IItemPedido item) {
        this.itens.add(item);
    }

    public List<IItemPedido> getItens() {
        return itens;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return "Categoria: " + nome;
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (IItemPedido item : itens) {
            total = total + item.getPreco();
        }
        return total;
    }

    @Override
    public int getCalorias() {
        int total = 0;
        for (IItemPedido item : itens) {
            total = total + item.getCalorias();
        }
        return total;
    }

    @Override
    public void aceitar(IVisitor visitor) {
        for (IItemPedido item : itens) {
            item.aceitar(visitor);
        }
    }
}
