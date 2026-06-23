package com.hamburgueria.criacao;

import com.hamburgueria.dominio.Acompanhamento;
import com.hamburgueria.dominio.Bebida;
import com.hamburgueria.dominio.Hamburguer;

public class FabricaComboVegetariano implements IFabricaCombo {

    @Override
    public Hamburguer criarHamburguer() {
        return new FabricaXSalada().criar();
    }

    @Override
    public Bebida criarBebida() {
        return new Bebida("Suco Natural", 9.0, 120, 400);
    }

    @Override
    public Acompanhamento criarAcompanhamento() {
        return new Acompanhamento("Salada", 8.0, 150);
    }
}
