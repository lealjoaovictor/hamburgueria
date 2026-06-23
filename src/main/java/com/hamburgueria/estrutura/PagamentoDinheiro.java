package com.hamburgueria.estrutura;

public class PagamentoDinheiro implements IFormaPagamento {

    @Override
    public boolean pagar(double valor) {
        return valor > 0;
    }

    @Override
    public String getNome() {
        return "Dinheiro";
    }
}
