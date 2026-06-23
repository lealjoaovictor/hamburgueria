package com.hamburgueria.estrutura;

public class GatewayPixExterno {

    public String enviarCobranca(long valorEmCentavos, String chavePix) {
        if (valorEmCentavos <= 0) {
            return "ERRO";
        }
        return "APROVADO:" + chavePix + ":" + valorEmCentavos;
    }
}
