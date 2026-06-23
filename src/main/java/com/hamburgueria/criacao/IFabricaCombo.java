package com.hamburgueria.criacao;

import com.hamburgueria.dominio.Acompanhamento;
import com.hamburgueria.dominio.Bebida;
import com.hamburgueria.dominio.Hamburguer;

public interface IFabricaCombo {

    Hamburguer criarHamburguer();

    Bebida criarBebida();

    Acompanhamento criarAcompanhamento();
}
