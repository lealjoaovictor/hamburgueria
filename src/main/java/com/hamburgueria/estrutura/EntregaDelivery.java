package com.hamburgueria.estrutura;

public class EntregaDelivery extends TipoEntrega {

    private double taxaEntrega;

    public EntregaDelivery(IFormaPagamento formaPagamento, double taxaEntrega) {
        super(formaPagamento);
        this.taxaEntrega = taxaEntrega;
    }

    @Override
    public String processar(double valor) {
        double total = valor + taxaEntrega;
        boolean pago = formaPagamento.pagar(total);
        if (pago) {
            return "Delivery pago com " + formaPagamento.getNome() + " - total R$ " + total;
        }
        return "Pagamento recusado";
    }
}
