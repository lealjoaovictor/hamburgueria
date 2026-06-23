package com.hamburgueria.comportamento;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class InterpretadorPreco implements IExpressaoPreco {

    private double resultado;

    public InterpretadorPreco(String formula) {
        Stack<Double> pilha = new Stack<>();
        List<String> tokens = Arrays.asList(formula.split(" "));
        Iterator<String> it = tokens.iterator();

        while (it.hasNext()) {
            String token = it.next();
            if (token.matches("\\d+(\\.\\d*)?")) {
                pilha.push(Double.parseDouble(token));
            } else if (token.equals("+")) {
                double esquerda = pilha.pop();
                double direita = Double.parseDouble(it.next());
                pilha.push(esquerda + direita);
            } else if (token.equals("-")) {
                double esquerda = pilha.pop();
                double direita = Double.parseDouble(it.next());
                pilha.push(esquerda - direita);
            } else if (token.equals("*")) {
                double esquerda = pilha.pop();
                double direita = Double.parseDouble(it.next());
                pilha.push(esquerda * direita);
            } else {
                throw new IllegalArgumentException("Token invalido: " + token);
            }
        }

        this.resultado = pilha.pop();
    }

    @Override
    public double interpretar() {
        return resultado;
    }
}
