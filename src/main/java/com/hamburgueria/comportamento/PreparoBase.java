package com.hamburgueria.comportamento;

import java.util.ArrayList;
import java.util.List;

public abstract class PreparoBase {

    protected List<String> passos;

    public PreparoBase() {
        this.passos = new ArrayList<>();
    }

    public final List<String> preparar() {
        acenderChapa();
        grelharProteina();
        montar();
        finalizar();
        return passos;
    }

    private void acenderChapa() {
        passos.add("Chapa acesa");
    }

    private void finalizar() {
        passos.add("Pedido embalado");
    }

    protected abstract void grelharProteina();

    protected abstract void montar();
}
