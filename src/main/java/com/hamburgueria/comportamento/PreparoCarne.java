package com.hamburgueria.comportamento;

public class PreparoCarne extends PreparoBase {

    @Override
    protected void grelharProteina() {
        passos.add("Hamburguer bovino grelhado");
    }

    @Override
    protected void montar() {
        passos.add("Montado com pao, carne e queijo");
    }
}
