# TechnoBru Help Desk

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)
![Versão](https://img.shields.io/badge/Versão-1.1.0-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Homologado-success?style=for-the-badge)
![Testes](https://img.shields.io/badge/Testes-30%2F30-success?style=for-the-badge)

> Sistema de gerenciamento de chamados técnicos desenvolvido em Java, com 30 testes unitários automatizados aprovados, documentação técnica e modelagem UML.

## Sobre o projeto

O TechnoBru Help Desk é um sistema de gerenciamento de chamados técnicos desenvolvido em Java, com foco na aplicação prática de programação orientada a objetos (POO), engenharia de software, qualidade de código e testes automatizados.

O sistema permite cadastrar, consultar, listar e gerenciar chamados técnicos, acompanhando todo o ciclo de vida de um atendimento, desde sua abertura até o encerramento.

A versão atual utiliza Java puro, com interface interativa pelo terminal e armazenamento de dados em memória. A versão 1.1.0 introduz melhorias estruturais, tipos enumerados, validações reutilizáveis e testes unitários automatizados com JUnit.

O projeto é autoral e será desenvolvido incrementalmente, acompanhando a evolução dos conhecimentos adquiridos durante minha formação em Análise e Desenvolvimento de Sistemas e meus estudos de desenvolvimento de software.

A proposta é evoluir para uma aplicação web completa, utilizando MySQL, Spring Boot, API REST e tecnologias frontend.

## Funcionalidades

- [x] Menu interativo pelo terminal
- [x] Cadastro de chamados técnicos
- [x] Geração automática e sequencial de identificadores
- [x] Listagem de chamados
- [x] Consulta de chamados por ID
- [x] Alteração de status
- [x] Encerramento de chamados
- [x] Validação dos dados cadastrados
- [x] Tratamento de exceções com mensagens personalizadas
- [x] Validação centralizada de entradas numéricas
- [x] Normalização das entradas de prioridade e status
- [x] Classificação de prioridades utilizando Enum
- [x] Controle do ciclo de vida utilizando Enum
- [x] Proteção da estrutura da coleção interna
- [x] Preservação da sequência de IDs após cadastros inválidos

## Tecnologias e ferramentas utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java | Desenvolvimento da aplicação |
| JUnit | Testes unitários automatizados |
| Git | Controle de versão |
| GitHub | Hospedagem e gerenciamento do repositório |
| UML | Modelagem do sistema |
| Lucidchart | Elaboração dos diagramas |
| Visual Studio Code | Ambiente de desenvolvimento |

## Conceitos aplicados

### Programação Java

- Programação orientada a objetos (POO)
- Encapsulamento
- Classes e objetos
- Construtores
- Métodos e parâmetros
- Getters e setters
- Modificadores de acesso
- Coleções com ArrayList
- Generics
- Tipos enumerados (Enum)
- Segurança de tipos (Type Safety)
- Expressões lambda
- Estruturas condicionais e de repetição
- Tratamento e propagação de exceções
- Validação de dados
- Conversão de tipos
- Cópia superficial de coleções (Shallow Copy)

### Engenharia de software

- Levantamento e análise de requisitos
- Definição de regras de negócio
- Modelagem UML
- Separação de responsabilidades
- Princípio DRY (Don't Repeat Yourself)
- Reutilização de métodos
- Refatoração de código
- Documentação técnica
- Desenvolvimento incremental

### Qualidade de software

- Testes manuais de homologação
- Testes unitários automatizados com JUnit
- Testes de regressão
- Isolamento de cenários de teste
- Validação de comportamentos esperados
- Validação de exceções

### Versionamento

- Controle de versão com Git
- Gerenciamento de branches
- Conventional Commits
- Versionamento semântico (Semantic Versioning)
- Gerenciamento de releases no GitHub

## Arquitetura do sistema

O sistema possui uma estrutura organizada em três classes principais e dois tipos enumerados, com responsabilidades distintas.

| Componente | Tipo | Responsabilidade |
|---|---|---|
| Main | Classe | Interface com o usuário, menu interativo, validação de entradas e apresentação das informações. |
| Chamado | Classe | Representação dos chamados técnicos, validação dos atributos e controle das transições de status. |
| GerenciadorChamados | Classe | Gerenciamento da coleção de chamados, geração de IDs, cadastro, consulta e operações sobre os chamados. |
| Prioridade | Enum | Representação das prioridades permitidas. |
| Status | Enum | Representação dos estados do ciclo de vida dos chamados. |

### Visão geral da arquitetura

```mermaid
flowchart TD
    U[Usuário] --> M[Main - Interface]
    M --> G[GerenciadorChamados - Serviço]
    M --> C[Chamado - Modelo]
    G --> C
    C --> P[Enum Prioridade]
    C --> S[Enum Status]
    G --> A[ArrayList - Armazenamento em memória]
```

A separação de responsabilidades facilita a manutenção do código, a execução de testes unitários e a integração de novas tecnologias em versões futuras.

## Estrutura do projeto

```text
java-helpdesk-technobru/
├── docs/
│   ├── uml/
│   │   ├── diagrama-de-atividade.svg
│   │   ├── diagrama-de-caso-de-uso.svg
│   │   ├── diagrama-de-classe.svg
│   │   └── diagrama-de-estados-do-chamado.svg
│   ├── requisitos.md
│   ├── regras-de-negocio.md
│   ├── diario-desenvolvimento.md
│   └── testes.md
├── src/
│   ├── model/
│   │   ├── Chamado.java
│   │   ├── Prioridade.java
│   │   └── Status.java
│   ├── service/
│   │   └── GerenciadorChamados.java
│   └── Main.java
├── test/
│   ├── ChamadoTest.java
│   └── GerenciadorChamadosTest.java
├── .gitignore
├── CHANGELOG.md
└── README.md
```

As dependências externas utilizadas localmente são armazenadas na pasta `lib/`, que não é versionada no GitHub.

Os arquivos compilados são armazenados nas pastas `bin/` e `test-bin/`.

## Regras de negócio

- Cada chamado possui um identificador único durante a execução do sistema.
- Os identificadores são números inteiros positivos, gerados sequencialmente.
- Todo chamado é iniciado com o status ABERTO.
- O título, o solicitante e a descrição são obrigatórios.
- Os campos obrigatórios de texto não podem ser nulos, vazios ou compostos exclusivamente por espaços em branco.
- As prioridades e os status devem corresponder aos tipos enumerados definidos.
- As alterações de status devem respeitar a sequência definida pelo sistema.
- Somente chamados resolvidos podem ser encerrados.
- Chamados encerrados não podem ser reabertos.
- Transições inválidas devem preservar o estado atual do chamado.
- Cadastros inválidos não devem ser armazenados nem consumir identificadores.

### Classificação de prioridades

| Prioridade | Descrição |
|---|---|
| ALTA | Problemas críticos ou com impacto significativo nas atividades. |
| MEDIA | Problemas que afetam parcialmente as atividades. |
| BAIXA | Solicitações ou problemas de menor impacto operacional. |

A versão atual não realiza ordenação automática dos atendimentos por prioridade.

### Ciclo de vida dos chamados

```mermaid
flowchart LR
    A[ABERTO] --> B[EM ATENDIMENTO]
    B --> C[RESOLVIDO]
    C --> D[ENCERRADO]
```

As transições devem respeitar essa sequência, impedindo alterações indevidas, retorno a estados anteriores e reabertura de chamados encerrados.

## Demonstração do sistema

### Menu principal

```text
====================================================
              TECHNOBRU HELP DESK
====================================================
[1] Cadastrar chamado
[2] Listar chamados
[3] Buscar chamado por ID
[4] Alterar status do chamado
[5] Encerrar chamado
[0] Sair do sistema
```

### Exemplo de chamado cadastrado

```text
ID: 1
Título: Computador não liga
Solicitante: Carlos
Prioridade: ALTA
Descrição: Computador não apresenta sinais de energia.
Status: ABERTO
--------------------------------
```

## Como executar o projeto

### Pré-requisitos

- JDK 11 ou superior para execução da aplicação.
- Git.
- Visual Studio Code com suporte ao Java (opcional).

### 1. Clonar o repositório

```bash
git clone https://github.com/brunoshrerdes/java-helpdesk-technobru.git
```

### 2. Acessar o diretório do projeto

```bash
cd java-helpdesk-technobru
```

### 3. Compilar o projeto

```bash
javac -encoding UTF-8 -d bin -sourcepath src src/Main.java
```

### 4. Executar a aplicação

```bash
java -cp bin Main
```

O sistema também pode ser executado diretamente pelo Visual Studio Code, utilizando as extensões de suporte ao Java.

## Testes e qualidade de software

O TechnoBru Help Desk utiliza testes manuais e automatizados para validar suas funcionalidades e regras de negócio.

### Testes manuais — v1.0.0

A primeira versão do sistema foi submetida a 35 testes manuais de homologação, realizados em 12/12/2026.

| Categoria | Testes | Aprovados |
|---|---:|---:|
| Menu principal | 5 | 5 |
| Cadastro de chamados | 7 | 7 |
| Listagem e busca | 6 | 6 |
| Alteração de status | 6 | 6 |
| Encerramento de chamados | 6 | 6 |
| Integridade dos dados e encerramento | 5 | 5 |
| **Total** | **35** | **35** |

**Resultado: 100% de aprovação nos cenários de homologação executados na versão 1.0.0.**

Os testes contemplaram operações válidas, entradas inválidas, tratamento de exceções, regras de negócio e integridade dos dados durante a execução da aplicação.

### Testes automatizados — v1.1.0

A versão 1.1.0 introduz testes unitários automatizados utilizando JUnit.

| Classe de teste | Executados | Aprovados | Falhas |
|---|---:|---:|---:|
| ChamadoTest | 20 | 20 | 0 |
| GerenciadorChamadosTest | 10 | 10 | 0 |
| **Total** | **30** | **30** | **0** |

**Resultado: 100% de aprovação nos cenários automatizados executados em 13/12/2026.**

Os testes foram executados inicialmente pelo Visual Studio Code e posteriormente validados em uma execução conjunta pelo terminal, utilizando JUnit Platform Console Standalone 1.14.5.

### Resultado consolidado da execução pelo terminal

| Indicador | Resultado |
|---|---:|
| Testes encontrados | 30 |
| Testes executados | 30 |
| Testes aprovados | 30 |
| Testes reprovados | 0 |
| Testes ignorados | 0 |
| Testes interrompidos | 0 |
| Tempo de execução registrado | 121 ms |
| Taxa de aprovação | 100% |

### Cenários contemplados

- Criação de chamados.
- Validação dos atributos obrigatórios.
- Alteração de prioridade e descrição.
- Transições válidas e inválidas de status.
- Geração automática e sequencial de identificadores.
- Preservação de IDs após cadastros inválidos.
- Busca e listagem de chamados.
- Proteção da estrutura da coleção interna.
- Encerramento de chamados.

### Recursos utilizados nos testes

- Anotação `@Test`.
- Anotação `@BeforeEach`.
- Método `assertEquals()`.
- Método `assertThrows()`.
- Método `assertTrue()`.

### Exemplo de teste automatizado

```java
@Test
void deveCriarChamadoComStatusAberto() {
    Chamado chamado = new Chamado(
        1,
        "Problema na impressora",
        "Bruno",
        Prioridade.ALTA,
        "Impressora não funciona"
    );

    assertEquals(Status.ABERTO, chamado.getStatus());
}
```

### Como executar os testes

#### Pré-requisitos

- JDK compatível com o projeto e com a versão do JUnit utilizada.
- JUnit Platform Console Standalone 1.14.5.
- Arquivos de teste

## Roadmap

### v1.0.0 — Sistema funcional em Java

- [x] Planejamento e levantamento de requisitos
- [x] Modelagem UML
- [x] Programação orientada a objetos
- [x] Desenvolvimento do menu interativo
- [x] Implementação das regras de negócio
- [x] 35 testes manuais aprovados
- [x] Publicação da Release v1.0.0

### v1.1.0 — Qualidade de código e testes automatizados

- [x] Refatoração da classe Main
- [x] Redução de código duplicado
- [x] Implementação dos Enums
- [x] Centralização das validações
- [x] Aprimoramento do tratamento de exceções
- [x] Implementação do JUnit
- [x] 30 testes automatizados aprovados
- [x] Atualização da documentação técnica
- [x] Atualização dos diagramas UML
- [x] Publicação da Release v1.1.0

### v1.2.0 — Persistência de dados

- [ ] Modelagem do banco de dados
- [ ] Criação das tabelas
- [ ] Integração com MySQL
- [ ] Conexão utilizando JDBC
- [ ] Implementação do padrão DAO
- [ ] Persistência dos chamados
- [ ] Testes de integração

### v2.0.0 — Backend e API REST

- [ ] Maven
- [ ] Spring Boot
- [ ] Desenvolvimento de API REST
- [ ] Arquitetura em camadas
- [ ] Testes dos endpoints

### v3.0.0 — Sistema web

- [ ] HTML, CSS e JavaScript
- [ ] Desenvolvimento do frontend
- [ ] Integração com o backend
- [ ] Painel de gerenciamento de chamados
- [ ] Interface responsiva

### v3.1.0 — Autenticação e permissões

- [ ] Cadastro de usuários
- [ ] Autenticação
- [ ] Autorização
- [ ] Controle de permissões

### v4.0.0 — Refinamento e publicação

- [ ] Revisão da arquitetura
- [ ] Refatorações complementares
- [ ] Ampliação dos testes
- [ ] Cobertura de código
- [ ] Integração contínua (CI)
- [ ] Docker
- [ ] Hospedagem da aplicação

O roadmap poderá sofrer alterações conforme a evolução
técnica e os requisitos do projeto.