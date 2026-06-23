package com.hamburgueria.estrutura;

import com.hamburgueria.dominio.Ingrediente;

import java.util.HashMap;
import java.util.Map;

public class FabricaIngredientes {

    private Map<String, Ingrediente> pool;

    public FabricaIngredientes() {
        this.pool = new HashMap<>();
    }

    public Ingrediente obter(String nome, double preco, int calorias) {
        if (!pool.containsKey(nome)) {
            pool.put(nome, new Ingrediente(nome, preco, calorias));
        }
        return pool.get(nome);
    }

    public int getQuantidadeCriada() {
        return pool.size();
    }
}
