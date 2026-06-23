package com.hamburgueria.comportamento;

public class SemDesconto implements ICalculoDesconto {

    @Override
    public double aplicar(double valor) {
        return valor;
    }

    @Override
    public String getDescricao() {
        return "Sem desconto";
    }
}
