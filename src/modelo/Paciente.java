package modelo;

import estruturas.ListaConsultas;

public class Paciente {
    private int prontuario;
    private String nome;
    private int idade;
    private ListaConsultas historico;

    public Paciente(int prontuario, String nome, int idade) {
        this.prontuario = prontuario;
        this.nome = nome;
        this.idade = idade;
        this.historico = new ListaConsultas();
    }

    public int getProntuario() {
        return prontuario;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public ListaConsultas getHistorico() {
        return historico;
    }

    @Override
    public String toString() {
        return "Prontuário " + prontuario + " | " + nome + " | " + idade + " anos";
    }
}
