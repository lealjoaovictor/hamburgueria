package com.hamburgueria.criacao;

import com.hamburgueria.dominio.Hamburguer;
import com.hamburgueria.dominio.Ingrediente;

public class FabricaXSalada extends FabricaHamburguer {

    @Override
    public Hamburguer criar() {
        return new HamburguerBuilder("X-Salada", 17.0)
                .comIngrediente(new Ingrediente("Hamburguer", 5.0, 250))
                .comIngrediente(new Ingrediente("Queijo", 3.0, 100))
                .comIngrediente(new Ingrediente("Alface", 1.0, 10))
                .comIngrediente(new Ingrediente("Tomate", 1.0, 15))
                .construir();
    }
}
