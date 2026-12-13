package estruturas;

import modelo.Consulta;

public class NoLista {
    Consulta consulta;
    NoLista proximo;

    NoLista(Consulta consulta) {
        this.consulta = consulta;
    }
}
