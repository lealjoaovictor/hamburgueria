package com.hamburgueria.comportamento;

import com.hamburgueria.dominio.Acompanhamento;
import com.hamburgueria.dominio.Bebida;
import com.hamburgueria.dominio.Hamburguer;

public interface IVisitor {

    void visitarHamburguer(Hamburguer hamburguer);

    void visitarBebida(Bebida bebida);

    void visitarAcompanhamento(Acompanhamento acompanhamento);

    void visitarIngredienteAdicional(String nome, double preco, int calorias);
}
