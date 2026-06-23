package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.IItemPedido;
import com.hamburgueria.dominio.Pedido;

public class ComandoAdicionarItem implements IComando {

    private Pedido pedido;
    private IItemPedido item;

    public ComandoAdicionarItem(Pedido pedido, IItemPedido item) {
        this.pedido = pedido;
        this.item = item;
    }

    @Override
    public void executar() {
        pedido.adicionarItem(item);
    }

    @Override
    public void desfazer() {
        pedido.getItens().remove(item);
    }
}
