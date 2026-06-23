package com.hamburgueria.estrutura;

public class EntregaBalcao extends TipoEntrega {

    public EntregaBalcao(IFormaPagamento formaPagamento) {
        super(formaPagamento);
    }

    @Override
    public String processar(double valor) {
        boolean pago = formaPagamento.pagar(valor);
        if (pago) {
            return "Retirada no balcao paga com " + formaPagamento.getNome() + " - total R$ " + valor;
        }
        return "Pagamento recusado";
    }
}
