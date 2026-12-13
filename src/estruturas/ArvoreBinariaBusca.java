package estruturas;

import modelo.Paciente;

public class ArvoreBinariaBusca {
    private NoArvore raiz;

    public boolean inserir(Paciente paciente) {
        if (buscar(paciente.getProntuario()) != null) {
            return false;
        }
        raiz = inserirRec(raiz, paciente);
        return true;
    }

    private NoArvore inserirRec(NoArvore no, Paciente paciente) {
        if (no == null) {
            return new NoArvore(paciente);
        }
        if (paciente.getProntuario() < no.paciente.getProntuario()) {
            no.esquerda = inserirRec(no.esquerda, paciente);
        } else {
            no.direita = inserirRec(no.direita, paciente);
        }
        return no;
    }

    public Paciente buscar(int prontuario) {
        NoArvore atual = raiz;
        while (atual != null) {
            if (prontuario == atual.paciente.getProntuario()) return atual.paciente;
            atual = prontuario < atual.paciente.getProntuario() ? atual.esquerda : atual.direita;
        }
        return null;
    }

    public boolean remover(int prontuario) {
        if (buscar(prontuario) == null) {
            return false;
        }
        raiz = removerRec(raiz, prontuario);
        return true;
    }

    private NoArvore removerRec(NoArvore no, int prontuario) {
        if (no == null) {
            return null;
        }
        if (prontuario < no.paciente.getProntuario()) {
            no.esquerda = removerRec(no.esquerda, prontuario);
        } else if (prontuario > no.paciente.getProntuario()) {
            no.direita = removerRec(no.direita, prontuario);
        } else {
            if (no.esquerda == null && no.direita == null) {
                return null;
            }
            if (no.esquerda == null) {
                return no.direita;
            }
            if (no.direita == null) {
                return no.esquerda;
            }
            NoArvore sucessor = menorNo(no.direita);
            no.paciente = sucessor.paciente;
            no.direita = removerRec(no.direita, sucessor.paciente.getProntuario());
        }
        return no;
    }

    private NoArvore menorNo(NoArvore no) {
        while (no.esquerda != null) {
            no = no.esquerda;
        }
        return no;
    }

    public void emOrdem() {
        if (raiz == null) {
            System.out.println("  Nenhum paciente cadastrado.");
            return;
        }
        emOrdemRec(raiz);
    }

    private void emOrdemRec(NoArvore no) {
        if (no == null){
            return;
        }
        emOrdemRec(no.esquerda);
        System.out.println("  " + no.paciente);
        emOrdemRec(no.direita);
    }

    public void preOrdem() {
        if (raiz == null) {
            System.out.println("  Nenhum paciente cadastrado.");
            return;
        }
        preOrdemRec(raiz);
    }

    private void preOrdemRec(NoArvore no) {
        if (no == null){
            return;
        }
        System.out.println("  " + no.paciente);
        preOrdemRec(no.esquerda);
        preOrdemRec(no.direita);
    }

    public void posOrdem() {
        if (raiz == null) {
            System.out.println("  Nenhum paciente cadastrado.");
            return;
        }
        posOrdemRec(raiz);
    }

    private void posOrdemRec(NoArvore no) {
        if (no == null){
            return;
        }
        posOrdemRec(no.esquerda);
        posOrdemRec(no.direita);
        System.out.println("  " + no.paciente);
    }
}
