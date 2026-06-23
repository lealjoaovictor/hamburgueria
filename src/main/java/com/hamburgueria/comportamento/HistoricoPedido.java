package com.hamburgueria.comportamento;

import java.util.ArrayList;
import java.util.List;

public class HistoricoPedido {

    private List<MementoPedido> snapshots;

    public HistoricoPedido() {
        this.snapshots = new ArrayList<>();
    }

    public void salvar(MementoPedido memento) {
        this.snapshots.add(memento);
    }

    public MementoPedido desfazer() {
        if (this.snapshots.isEmpty()) {
            return null;
        }
        return this.snapshots.remove(this.snapshots.size() - 1);
    }

    public int getQuantidadeSnapshots() {
        return snapshots.size();
    }
}
