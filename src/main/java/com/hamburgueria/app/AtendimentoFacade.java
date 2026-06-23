package com.hamburgueria.app;

import com.hamburgueria.comportamento.ICalculoDesconto;
import com.hamburgueria.comportamento.ValidadorItens;
import com.hamburgueria.comportamento.ValidadorPedido;
import com.hamburgueria.comportamento.ValidadorValorMinimo;
import com.hamburgueria.dominio.Pedido;
import com.hamburgueria.estrutura.CaixaProxy;
import com.hamburgueria.estrutura.ICaixa;
import com.hamburgueria.estrutura.TipoEntrega;

public class AtendimentoFacade {

    private Hamburgueria hamburgueria;
    private ICaixa caixa;

    public AtendimentoFacade() {
        this.hamburgueria = Hamburgueria.getInstancia();
        this.caixa = new CaixaProxy();
    }

    public Pedido abrirPedido() {
        return hamburgueria.novoPedido();
    }

    public String validarPedido(Pedido pedido) {
        ValidadorPedido validadorItens = new ValidadorItens();
        ValidadorPedido validadorValor = new ValidadorValorMinimo(10.0);
        validadorItens.setProximo(validadorValor);

        String erro = validadorItens.validar(pedido);
        if (erro != null) {
            return erro;
        }
        return "Pedido valido";
    }

    public double fecharConta(Pedido pedido, ICalculoDesconto desconto) {
        pedido.setCalculoDesconto(desconto);
        return pedido.getValorFinal();
    }

    public String finalizar(Pedido pedido, TipoEntrega tipoEntrega) {
        double valor = pedido.getValorFinal();
        String resultadoEntrega = tipoEntrega.processar(valor);
        caixa.registrarVenda(valor);
        return resultadoEntrega;
    }

    public ICaixa getCaixa() {
        return caixa;
    }
}
