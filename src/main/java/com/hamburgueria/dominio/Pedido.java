package com.hamburgueria.dominio;

import com.hamburgueria.comportamento.ICalculoDesconto;
import com.hamburgueria.comportamento.IEstadoPedido;
import com.hamburgueria.comportamento.IObservadorPedido;
import com.hamburgueria.comportamento.MementoPedido;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Pedido implements Iterable<IItemPedido> {

    private int numero;
    private List<IItemPedido> itens;
    private IEstadoPedido estado;
    private List<IObservadorPedido> observadores;
    private ICalculoDesconto calculoDesconto;

    public Pedido(int numero, IEstadoPedido estadoInicial) {
        this.numero = numero;
        this.itens = new ArrayList<>();
        this.estado = estadoInicial;
        this.observadores = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public void adicionarItem(IItemPedido item) {
        this.itens.add(item);
    }

    public List<IItemPedido> getItens() {
        return itens;
    }

    public double getValorBruto() {
        double total = 0;
        for (IItemPedido item : itens) {
            total = total + item.getPreco();
        }
        return total;
    }

    public double getValorFinal() {
        double bruto = getValorBruto();
        if (calculoDesconto != null) {
            return calculoDesconto.aplicar(bruto);
        }
        return bruto;
    }

    public void setCalculoDesconto(ICalculoDesconto calculoDesconto) {
        this.calculoDesconto = calculoDesconto;
    }

    public IEstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(IEstadoPedido estado) {
        this.estado = estado;
        notificarObservadores();
    }

    public void avancarEstado() {
        estado.avancar(this);
    }

    public void inscrever(IObservadorPedido observador) {
        this.observadores.add(observador);
    }

    private void notificarObservadores() {
        for (IObservadorPedido o : observadores) {
            o.atualizar(this);
        }
    }

    public MementoPedido salvar() {
        return new MementoPedido(new ArrayList<>(this.itens), estado.getNome());
    }

    public void restaurar(MementoPedido memento) {
        this.itens = new ArrayList<>(memento.getItens());
    }

    @Override
    public Iterator<IItemPedido> iterator() {
        return itens.iterator();
    }
}
