package servico;

import estruturas.ArvoreBinariaBusca;
import estruturas.FilaTriagem;
import modelo.Consulta;
import modelo.Paciente;
import modelo.Prioridade;

public class HospitalService {
    private ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();
    private FilaTriagem filaTriagem = new FilaTriagem();

    public boolean cadastrarPaciente(int prontuario, String nome, int idade) {
        return arvore.inserir(new Paciente(prontuario, nome, idade));
    }

    public Paciente buscarPaciente(int prontuario) {
        return arvore.buscar(prontuario);
    }

    public boolean chegarNaEmergencia(int prontuario, Prioridade prioridade) {
        Paciente paciente = arvore.buscar(prontuario);
        if (paciente == null){
            return false;
        }
        return filaTriagem.adicionar(paciente, prioridade);
    }

    public Paciente chamarProximo() {
        return filaTriagem.remover();
    }

    public void registrarConsulta(Paciente paciente, String data, String medico, String diagnostico) {
        paciente.getHistorico().adicionar(new Consulta(data, medico, diagnostico));
    }

    public boolean removerPaciente(int prontuario) {
        filaTriagem.removerPorProntuario(prontuario);
        return arvore.remover(prontuario);
    }

    public void listarEmOrdem() {
        arvore.emOrdem();
    }

    public void listarPreOrdem() {
        arvore.preOrdem();
    }

    public void listarPosOrdem() {
        arvore.posOrdem();
    }

    public void listarFila() {
        filaTriagem.listar();
    }

    public boolean filaVazia() {
        return filaTriagem.estaVazia();
    }
}
