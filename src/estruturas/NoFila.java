package estruturas;

import modelo.Paciente;

public class NoFila {
    Paciente paciente;
    NoFila proximo;

    NoFila(Paciente paciente) {
        this.paciente = paciente;
    }
}
