package estruturas;

import modelo.Paciente;

public class NoArvore {
    Paciente paciente;
    NoArvore esquerda;
    NoArvore direita;

    NoArvore(Paciente paciente) {
        this.paciente = paciente;
    }
}
