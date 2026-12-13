package estruturas;

import modelo.Paciente;
import modelo.Prioridade;

public class FilaTriagem {
    private FilaEspera grave = new FilaEspera();
    private FilaEspera medio = new FilaEspera();
    private FilaEspera leve = new FilaEspera();

    public boolean adicionar(Paciente paciente, Prioridade prioridade) {
        if (buscar(paciente.getProntuario()) != null){
            return false;
        }
        escolherFila(prioridade).adicionar(paciente);
        return true;
    }

    public Paciente remover() {
        if (!grave.estaVazia()){
            return grave.remover();
        }
        if (!medio.estaVazia()){
            return medio.remover();
        }
        if (!leve.estaVazia()){
            return leve.remover();
        }
        return null;
    }

    public Paciente buscar(int prontuario) {
        Paciente encontrado = grave.buscar(prontuario);
        if (encontrado == null){
            encontrado = medio.buscar(prontuario);
        }
        if (encontrado == null) {
            encontrado = leve.buscar(prontuario);
        }
        return encontrado;
    }

    public boolean removerPorProntuario(int prontuario) {
        return grave.removerPorProntuario(prontuario)
                || medio.removerPorProntuario(prontuario)
                || leve.removerPorProntuario(prontuario);
    }

    public void listar() {
        System.out.println(" [GRAVE]");
        grave.listar();
        System.out.println(" [MÉDIO]");
        medio.listar();
        System.out.println(" [LEVE]");
        leve.listar();
    }

    public boolean estaVazia() {
        return grave.estaVazia() && medio.estaVazia() && leve.estaVazia();
    }

    private FilaEspera escolherFila(Prioridade prioridade) {
        switch (prioridade) {
            case GRAVE:
                return grave;
            case MEDIO:
                return medio;
            default:
                return leve;
        }
    }
}
