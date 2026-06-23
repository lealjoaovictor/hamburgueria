package com.hamburgueria.estrutura;

public abstract class TipoEntrega {

    protected IFormaPagamento formaPagamento;

    public TipoEntrega(IFormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public abstract String processar(double valor);
}
