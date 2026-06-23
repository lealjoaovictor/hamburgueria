package com.hamburgueria.criacao;

import com.hamburgueria.dominio.Hamburguer;
import com.hamburgueria.dominio.Ingrediente;

public class FabricaXBurguer extends FabricaHamburguer {

    @Override
    public Hamburguer criar() {
        return new HamburguerBuilder("X-Burguer", 15.0)
                .comIngrediente(new Ingrediente("Hamburguer", 5.0, 250))
                .comIngrediente(new Ingrediente("Queijo", 3.0, 100))
                .construir();
    }
}
