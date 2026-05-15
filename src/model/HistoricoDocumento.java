package model;

import memento.MementoDocumento;

import java.util.Stack;

public class HistoricoDocumento {
    private Stack<MementoDocumento> historico = new Stack<>();

    public void adicionarDocumento(MementoDocumento memento) {
        historico.push(memento);
    }

    public MementoDocumento ultimoDocumento() {
        if(!historico.isEmpty()){
            return historico.pop();

        }

        return null;
    }

    public Stack<MementoDocumento> getHistorico() {
        return historico;
    }

    public void exibir() {
        for(MementoDocumento memento : historico){
            memento.exibirMemento();
        }
     }
}
