package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Pedido;

public class ValidadorValorMinimo extends ValidadorPedido {

    private double valorMinimo;

    public ValidadorValorMinimo(double valorMinimo) {
        this.valorMinimo = valorMinimo;
    }

    @Override
    protected String verificar(Pedido pedido) {
        if (pedido.getValorBruto() < valorMinimo) {
            return "Pedido abaixo do valor minimo de R$ " + valorMinimo;
        }
        return null;
    }
}
