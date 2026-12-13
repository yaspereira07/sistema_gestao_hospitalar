package estruturas;

import modelo.Consulta;

public class ListaConsultas {
    private NoLista inicio;
    private int tamanho;

    public void adicionar(Consulta consulta) {
        NoLista novo = new NoLista(consulta);
        if (inicio == null) {
            inicio = novo;
        } else {
            NoLista atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
        tamanho++;
    }

    public Consulta buscar(String data) {
        NoLista atual = inicio;
        while (atual != null) {
            if (atual.consulta.getData().equals(data)) {
                return atual.consulta;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public boolean remover(String data) {
        if (inicio == null) {
            return false;
        }
        if (inicio.consulta.getData().equals(data)) {
            inicio = inicio.proximo;
            tamanho--;
            return true;
        }
        NoLista atual = inicio;
        while (atual.proximo != null) {
            if (atual.proximo.consulta.getData().equals(data)) {
                atual.proximo = atual.proximo.proximo;
                tamanho--;
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public void listar() {
        if (inicio == null) {
            System.out.println("  Nenhuma consulta registrada.");
            return;
        }
        NoLista atual = inicio;
        while (atual != null) {
            System.out.println("  " + atual.consulta);
            atual = atual.proximo;
        }
    }

    public int getTamanho() {
        return tamanho;
    }
}
