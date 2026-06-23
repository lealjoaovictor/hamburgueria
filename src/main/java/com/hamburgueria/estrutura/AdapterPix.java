package com.hamburgueria.estrutura;

public class AdapterPix implements IFormaPagamento {

    private GatewayPixExterno gateway;
    private String chavePix;

    public AdapterPix(GatewayPixExterno gateway, String chavePix) {
        this.gateway = gateway;
        this.chavePix = chavePix;
    }

    @Override
    public boolean pagar(double valor) {
        long centavos = (long) (valor * 100);
        String resposta = gateway.enviarCobranca(centavos, chavePix);
        return resposta.startsWith("APROVADO");
    }

    @Override
    public String getNome() {
        return "PIX";
    }
}
