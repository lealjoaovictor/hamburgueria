package com.hamburgueria.criacao;

import com.hamburgueria.dominio.Hamburguer;
import com.hamburgueria.dominio.Ingrediente;

public class HamburguerBuilder {

    private Hamburguer hamburguer;

    public HamburguerBuilder(String nome, double precoBase) {
        this.hamburguer = new Hamburguer(nome, precoBase);
    }

    public HamburguerBuilder comIngrediente(Ingrediente ingrediente) {
        this.hamburguer.adicionarIngrediente(ingrediente);
        return this;
    }

    public Hamburguer construir() {
        return this.hamburguer;
    }
}
