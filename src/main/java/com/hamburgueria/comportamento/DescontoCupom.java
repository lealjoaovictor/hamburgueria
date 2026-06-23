package com.hamburgueria.comportamento;

public class DescontoCupom implements ICalculoDesconto {

    private double percentual;

    public DescontoCupom(double percentual) {
        this.percentual = percentual;
    }

    @Override
    public double aplicar(double valor) {
        return valor - (valor * percentual / 100.0);
    }

    @Override
    public String getDescricao() {
        return "Cupom de " + percentual + "%";
    }
}
