package com.hamburgueria.criacao;

import com.hamburgueria.dominio.Hamburguer;

import java.util.HashMap;
import java.util.Map;

public class CatalogoHamburgueres {

    private Map<String, Hamburguer> modelos;

    public CatalogoHamburgueres() {
        this.modelos = new HashMap<>();
    }

    public void registrar(String chave, Hamburguer modelo) {
        this.modelos.put(chave, modelo);
    }

    public Hamburguer criar(String chave) {
        Hamburguer modelo = this.modelos.get(chave);
        if (modelo == null) {
            return null;
        }
        return modelo.clone();
    }

    public int getQuantidadeModelos() {
        return modelos.size();
    }
}
