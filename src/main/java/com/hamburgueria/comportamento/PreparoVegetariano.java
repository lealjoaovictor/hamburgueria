package com.hamburgueria.comportamento;

public class PreparoVegetariano extends PreparoBase {

    @Override
    protected void grelharProteina() {
        passos.add("Hamburguer de grao-de-bico grelhado");
    }

    @Override
    protected void montar() {
        passos.add("Montado com pao integral, salada e molho especial");
    }
}
