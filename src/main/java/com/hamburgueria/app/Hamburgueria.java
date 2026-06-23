package com.hamburgueria.app;

import com.hamburgueria.comportamento.EstadoRecebido;
import com.hamburgueria.dominio.Pedido;

public class Hamburgueria {

    private static final Hamburgueria INSTANCIA = new Hamburgueria();

    private String nome;
    private int contadorPedidos;

    private Hamburgueria() {
        this.nome = "Hamburgueria Design Patterns";
        this.contadorPedidos = 0;
    }

    public static Hamburgueria getInstancia() {
        return INSTANCIA;
    }

    public String getNome() {
        return nome;
    }

    public Pedido novoPedido() {
        this.contadorPedidos = this.contadorPedidos + 1;
        return new Pedido(this.contadorPedidos, new EstadoRecebido());
    }

    public int getTotalPedidos() {
        return contadorPedidos;
    }

    public void reiniciarContador() {
        this.contadorPedidos = 0;
    }
}
