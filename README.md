# Sistema de Gestão Hospitalar e Triagem

Trabalho Final da disciplina **Estrutura de Dados 2026.2** (Universidade Católica do Salvador, Profª Karina Leite).
**Tema 02:** Sistema de Gestão Hospitalar e Triagem.

Aplicação de console em **Java** que simula o cadastro de pacientes de um hospital e o atendimento na emergência com triagem por gravidade. Todas as estruturas de dados foram **implementadas manualmente**, sem `Collections` (`ArrayList`, `LinkedList`, `Queue` etc.).

## Estruturas de dados

| Estrutura | Classe | Papel no sistema |
|---|---|---|
| **Árvore Binária de Busca (ABB)** | `ArvoreBinariaBusca` | Cadastro de pacientes, com busca pelo prontuário |
| **Fila** | `FilaEspera` | Fila FIFO de pacientes em espera |
| **Fila de triagem** | `FilaTriagem` | Três filas (grave, médio e leve) que decidem quem é chamado primeiro |
| **Lista Encadeada** | `ListaConsultas` | Histórico de consultas de cada paciente |

### Operações implementadas

- **ABB:** `inserir`, `buscar`, `remover` (tratando nó folha, nó com 1 filho e nó com 2 filhos) e percursos **in-ordem**, **pré-ordem** e **pós-ordem**.
- **Fila / Fila de triagem:** `adicionar`, `remover`, `buscar`, `removerPorProntuario` e `listar`.
- **Lista Encadeada:** `adicionar`, `buscar`, `remover` e `listar`.

## Triagem por gravidade

A gravidade é representada pelo enum `Prioridade`:

```java
public enum Prioridade {
    GRAVE,
    MEDIO,
    LEVE
}
```

| Gravidade | Regra de atendimento |
|---|---|
| `GRAVE` | Atendido primeiro, passando na frente de médios e leves |
| `MEDIO` | Atendido quando não há graves esperando |
| `LEVE` | Atendido quando não há graves nem médios esperando |

- Dentro de cada nível, vale a **ordem de chegada** (FIFO).
- A `FilaTriagem` mantém uma `FilaEspera` para cada nível e, ao chamar o próximo paciente, procura primeiro na fila de graves, depois na de médios e por último na de leves.
- A gravidade pertence ao **atendimento**, e não ao cadastro: o mesmo paciente pode chegar leve em um dia e grave em outro.
- Um paciente não pode estar em duas filas ao mesmo tempo.

## Como as estruturas se conectam

```
Main (menu)
   │
HospitalService  ──►  ArvoreBinariaBusca  (pacientes, chave = prontuário)
   │                         │
   │                         └─► Paciente ──► ListaConsultas (histórico)
   │
   └───────────────►  FilaTriagem  ──► FilaEspera (grave | médio | leve)
```

1. O paciente é **cadastrado** na ABB.
2. Ao chegar na emergência, é buscado na ABB e entra na **fila de triagem** com uma gravidade.
3. Ao **chamar o próximo**, sai da fila


## Funcionalidades

- Cadastrar, buscar e remover pacientes
- Listar pacientes em in-ordem, pré-ordem e pós-ordem
- Registrar a chegada de um paciente na emergência, informando a gravidade
- Visualizar a fila de espera separada por gravidade
- Chamar o próximo paciente e registrar a consulta (data, médico e diagnóstico)
- Consultar o histórico de consultas de um paciente

## Regras do trabalho atendidas

- Aplicação em Java com a ABB como estrutura central e duas estruturas auxiliares (fila e lista encadeada)
- Nenhuma estrutura pronta do Java; a única classe de `java.util` usada é o `Scanner`, para ler o teclado
- Código organizado em camadas, com orientação a objetos e encapsulamento

## Equipe

- [Ana Jaqueline Gomes Souza dos Santos]
- [Bruno dos Santos Souza]
- [Vinícius Barbosa Venegeroles Dos Santos]
- [Yasmin Morais Melo Lima Pereira]
