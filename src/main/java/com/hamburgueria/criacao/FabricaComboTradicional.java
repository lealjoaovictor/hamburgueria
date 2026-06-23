package com.hamburgueria.criacao;

import com.hamburgueria.dominio.Acompanhamento;
import com.hamburgueria.dominio.Bebida;
import com.hamburgueria.dominio.Hamburguer;

public class FabricaComboTradicional implements IFabricaCombo {

    @Override
    public Hamburguer criarHamburguer() {
        return new FabricaXBurguer().criar();
    }

    @Override
    public Bebida criarBebida() {
        return new Bebida("Refrigerante", 7.0, 200, 500);
    }

    @Override
    public Acompanhamento criarAcompanhamento() {
        return new Acompanhamento("Batata Frita", 10.0, 400);
    }
}
