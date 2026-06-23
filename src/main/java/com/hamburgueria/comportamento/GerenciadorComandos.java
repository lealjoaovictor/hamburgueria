package com.hamburgueria.comportamento;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorComandos {

    private List<IComando> historico;

    public GerenciadorComandos() {
        this.historico = new ArrayList<>();
    }

    public void executar(IComando comando) {
        comando.executar();
        historico.add(comando);
    }

    public void desfazerUltimo() {
        if (historico.isEmpty()) {
            return;
        }
        IComando ultimo = historico.remove(historico.size() - 1);
        ultimo.desfazer();
    }

    public int getQuantidadeComandos() {
        return historico.size();
    }
}
