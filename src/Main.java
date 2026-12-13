import java.util.Scanner;
import modelo.Paciente;
import modelo.Prioridade;
import servico.HospitalService;

public class Main {
    private static Scanner entrada = new Scanner(System.in);
    private static HospitalService hospital = new HospitalService();

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Escolha: ", 0);
            executar(opcao);
        } while (opcao != 0);
        entrada.close();
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("===== HOSPITAL - TRIAGEM =====");
        System.out.println("1 - Cadastrar paciente");
        System.out.println("2 - Registrar chegada na emergência");
        System.out.println("3 - Chamar próximo e registrar consulta");
        System.out.println("4 - Ver fila de espera");
        System.out.println("5 - Consultar histórico de consultas");
        System.out.println("6 - Listar pacientes cadastrados");
        System.out.println("7 - Buscar paciente");
        System.out.println("8 - Remover paciente");
        System.out.println("0 - Sair");
    }

    private static void executar(int opcao) {
        switch (opcao) {
            case 1: cadastrar(); break;
            case 2: registrarChegada(); break;
            case 3: atenderProximo(); break;
            case 4: hospital.listarFila(); break;
            case 5: consultarHistorico(); break;
            case 6: listarPacientes(); break;
            case 7: buscar(); break;
            case 8: remover(); break;
            case 0: System.out.println("Encerrando..."); break;
            default: System.err.println("Opção inválida.");
        }
    }

    private static void cadastrar() {
        int prontuario = lerInt("Prontuário: ", 1);
        String nome = lerTexto("Nome: ");
        int idade = lerInt("Idade: ", 0);
        if (hospital.cadastrarPaciente(prontuario, nome, idade)) {
            System.out.println("Paciente cadastrado.");
        } else {
            System.err.println("Já existe paciente com esse prontuário.");
        }
    }

    private static void registrarChegada() {
        int prontuario = lerInt("Prontuário: ", 1);
        if (hospital.buscarPaciente(prontuario) == null) {
            System.err.println("Paciente não cadastrado.");
            return;
        }
        Prioridade prioridade = lerPrioridade();
        if (hospital.chegarNaEmergencia(prontuario, prioridade)) {
            System.out.println("Paciente adicionado à fila como " + prioridade + ".");
        } else {
            System.err.println("Paciente já está na fila de espera.");
        }
    }

    private static void atenderProximo() {
        Paciente paciente = hospital.chamarProximo();
        if (paciente == null) {
            System.err.println("Fila vazia.");
            return;
        }
        System.out.println("Chamando: " + paciente);
        String data = lerTexto("Data da consulta: ");
        String medico = lerTexto("Médico: ");
        String diagnostico = lerTexto("Diagnóstico: ");
        hospital.registrarConsulta(paciente, data, medico, diagnostico);
        System.out.println("Consulta registrada no histórico.");
    }

    private static void consultarHistorico() {
        int prontuario = lerInt("Prontuário: ", 1);
        Paciente paciente = hospital.buscarPaciente(prontuario);
        if (paciente == null) {
            System.err.println("Paciente não cadastrado.");
            return;
        }
        System.out.println(paciente);
        paciente.getHistorico().listar();
    }

    private static void listarPacientes() {
        System.out.println("1 - Em ordem | 2 - Pré-ordem | 3 - Pós-ordem");
        int tipo = lerInt("Percurso: ", 1);
        switch (tipo) {
            case 1: hospital.listarEmOrdem(); break;
            case 2: hospital.listarPreOrdem(); break;
            case 3: hospital.listarPosOrdem(); break;
            default: System.err.println("Opção inválida.");
        }
    }

    private static void buscar() {
        int prontuario = lerInt("Prontuário: ", 1);
        Paciente paciente = hospital.buscarPaciente(prontuario);
        if (paciente == null) {
            System.err.println("Paciente não encontrado.");
        } else {
            System.out.println(paciente);
        }
    }

    private static void remover() {
        int prontuario = lerInt("Prontuário: ", 1);
        if (hospital.removerPaciente(prontuario)) {
            System.out.println("Paciente removido.");
        } else {
            System.err.println("Paciente não encontrado.");
        }
    }

    private static Prioridade lerPrioridade() {
        while (true) {
            System.out.println("1 - Grave | 2 - Médio | 3 - Leve");
            int opcao = lerInt("Gravidade: ", 1);
            if (opcao == 1) return Prioridade.GRAVE;
            if (opcao == 2) return Prioridade.MEDIO;
            if (opcao == 3) return Prioridade.LEVE;
            System.err.println("Opção inválida.");
        }
    }

    private static int lerInt(String mensagem, int minimo) {
        while (true) {
            System.out.print(mensagem);
            String linha = entrada.nextLine().trim();
            try {
                int valor = Integer.parseInt(linha);
                if (valor >= minimo) return valor;
                System.err.println("O valor deve ser no mínimo " + minimo + ".");
            } catch (NumberFormatException e) {
                System.err.println("Digite um número inteiro.");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        while (true) {
            System.err.print(mensagem);
            String linha = entrada.nextLine().trim();
            if (!linha.isEmpty()) return linha;
            System.err.println("O campo não pode ficar vazio.");
        }
    }
}
