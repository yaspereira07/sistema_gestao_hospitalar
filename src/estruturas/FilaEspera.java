package estruturas;

import modelo.Paciente;

public class FilaEspera {
    private NoFila inicio;
    private NoFila fim;
    private int tamanho;

    public void adicionar(Paciente paciente) {
        NoFila novo = new NoFila(paciente);
        if (fim == null) {
            inicio = novo;
        } else {
            fim.proximo = novo;
        }
        fim = novo;
        tamanho++;
    }

    public Paciente remover() {
        if (inicio == null) {
            return null;
        }
        Paciente paciente = inicio.paciente;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return paciente;
    }

    public Paciente buscar(int prontuario) {
        NoFila atual = inicio;
        while (atual != null) {
            if (atual.paciente.getProntuario() == prontuario) {
                return atual.paciente;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public boolean removerPorProntuario(int prontuario) {
        if (inicio == null) {
            return false;
        }
        if (inicio.paciente.getProntuario() == prontuario) {
            remover();
            return true;
        }
        NoFila atual = inicio;
        while (atual.proximo != null) {
            if (atual.proximo.paciente.getProntuario() == prontuario) {
                if (atual.proximo == fim){
                    fim = atual;
                }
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
            System.out.println("  Fila vazia.");
            return;
        }
        NoFila atual = inicio;
        int posicao = 1;
        while (atual != null) {
            System.out.println("  " + posicao++ + "º - " + atual.paciente);
            atual = atual.proximo;
        }
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }
}
