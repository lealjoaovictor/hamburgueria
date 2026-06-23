package com.hamburgueria.estrutura;

public interface IFormaPagamento {

    boolean pagar(double valor);

    String getNome();
}
