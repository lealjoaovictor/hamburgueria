package com.hamburgueria.estrutura;

public class CaixaReal implements ICaixa {

    private double saldo;

    public CaixaReal() {
        this.saldo = 0;
    }

    @Override
    public String registrarVenda(double valor) {
        this.saldo = this.saldo + valor;
        return "Venda registrada. Saldo: R$ " + saldo;
    }

    @Override
    public String estornar(double valor, boolean gerente) {
        this.saldo = this.saldo - valor;
        return "Estorno de R$ " + valor + " realizado";
    }

    public double getSaldo() {
        return saldo;
    }
}
