package com.hamburgueria.estrutura;

public class CaixaProxy implements ICaixa {

    private CaixaReal caixaReal;

    public CaixaProxy() {
        this.caixaReal = null;
    }

    private CaixaReal getCaixaReal() {
        if (this.caixaReal == null) {
            this.caixaReal = new CaixaReal();
        }
        return this.caixaReal;
    }

    @Override
    public String registrarVenda(double valor) {
        return getCaixaReal().registrarVenda(valor);
    }

    @Override
    public String estornar(double valor, boolean gerente) {
        if (!gerente) {
            throw new IllegalArgumentException("Apenas gerentes podem estornar.");
        }
        return getCaixaReal().estornar(valor, gerente);
    }

    public boolean caixaInicializado() {
        return this.caixaReal != null;
    }
}
