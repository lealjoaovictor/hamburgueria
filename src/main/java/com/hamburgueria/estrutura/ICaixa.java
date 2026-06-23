package com.hamburgueria.estrutura;

public interface ICaixa {

    String registrarVenda(double valor);

    String estornar(double valor, boolean gerente);
}
