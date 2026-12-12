
# TechnoBru Help Desk

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)
![Versão](https://img.shields.io/badge/Versão-1.0.0-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Homologado-success?style=for-the-badge)

## Sobre o projeto

O TechnoBru Help Desk é um sistema de gerenciamento de chamados técnicos desenvolvido em Java, com foco na aplicação prática de programação orientada a objetos (POO), boas práticas de desenvolvimento e engenharia de software.

O sistema permite cadastrar, consultar, listar e gerenciar chamados técnicos, acompanhando todo o ciclo de vida de um atendimento, desde sua abertura até o encerramento.

A primeira versão foi desenvolvida em Java puro, sem utilização de frameworks, com interface interativa pelo terminal e armazenamento de dados em memória.

O projeto é autoral e será desenvolvido incrementalmente, acompanhando a evolução dos conhecimentos adquiridos durante minha formação em Análise e Desenvolvimento de Sistemas e meus estudos de programação.

## Funcionalidades

- [x] Menu interativo pelo terminal
- [x] Cadastro de chamados técnicos
- [x] Geração automática de identificadores
- [x] Listagem de chamados
- [x] Consulta de chamados por ID
- [x] Alteração de status
- [x] Encerramento de chamados
- [x] Validação dos dados cadastrados
- [x] Tratamento de exceções
- [x] Validação de entradas numéricas
- [x] Normalização de prioridades e status
- [x] Controle do ciclo de vida dos chamados

## Tecnologias e ferramentas utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java | Desenvolvimento da aplicação |
| Git | Controle de versão |
| GitHub | Hospedagem e gerenciamento do repositório |
| UML | Modelagem do sistema |
| Lucidchart | Elaboração dos diagramas |
| Visual Studio Code | Ambiente de desenvolvimento |

## Conceitos aplicados

Durante o desenvolvimento do projeto, foram aplicados os seguintes conceitos:

- Programação orientada a objetos (POO)
- Encapsulamento
- Classes e objetos
- Construtores
- Métodos e parâmetros
- Getters e setters
- Coleções com ArrayList
- Estruturas condicionais e de repetição
- Tratamento de exceções com try/catch
- Validação de dados
- Separação de responsabilidades
- Princípio DRY (Don't Repeat Yourself)
- Modelagem UML
- Levantamento de requisitos
- Definição de regras de negócio
- Testes manuais de software
- Versionamento com Git

## Arquitetura do sistema

O sistema possui uma estrutura organizada em três classes principais, com responsabilidades distintas.

| Classe | Responsabilidade |
|---|---|
| Main | Interface com o usuário, menu interativo e tratamento das entradas. |
| Chamado | Representação dos chamados técnicos, validação dos atributos e controle das transições de status. |
| GerenciadorChamados | Gerenciamento da coleção de chamados, geração de IDs, cadastro, consulta e operações sobre os chamados. |

A separação de responsabilidades facilita a manutenção do código e a implementação de novas funcionalidades em versões futuras.

## Estrutura do projeto

```text
java-helpdesk-technobru/
├── docs/
│   ├── uml/
│   ├── requisitos.md
│   ├── regras-de-negocio.md
│   └── diario-desenvolvimento.md
├── src/
│   ├── model/
│   │   └── Chamado.java
│   ├── service/
│   │   └── GerenciadorChamados.java
│   └── Main.java
├── .gitignore
├── CHANGELOG.md
└── README.md
```

## Regras de negócio

- Cada chamado possui um identificador único durante a execução do sistema.
- Todo chamado é iniciado com o status ABERTO.
- O título, o solicitante e a descrição são obrigatórios.
- As prioridades permitidas são ALTA, MEDIA e BAIXA.
- As alterações de status devem respeitar a sequência definida pelo sistema.
- Somente chamados resolvidos podem ser encerrados.
- Chamados encerrados não podem ser reabertos.
- Cadastros inválidos não devem ser armazenados.

### Ciclo de vida dos chamados

```mermaid
flowchart LR
    A[ABERTO] --> B[EM ANDAMENTO]
    B --> C[RESOLVIDO]
    C --> D[ENCERRADO]
```

As transições devem respeitar essa sequência, impedindo alterações indevidas no ciclo de atendimento.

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

- JDK 11 ou superior
- Git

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

## Testes e homologação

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

**Resultado: 100% de aprovação nos cenários de homologação executados.**

Os testes contemplaram operações válidas, entradas inválidas, tratamento de exceções, regras de negócio e integridade dos dados durante a execução da aplicação.

## Documentação

O projeto possui documentação técnica elaborada durante suas etapas de planejamento e desenvolvimento.

- [Requisitos do sistema](docs/requisitos.md)
- [Regras de negócio](docs/regras-de-negocio.md)
- [Diagramas UML](docs/uml/)
- [Diário de desenvolvimento](docs/diario-desenvolvimento.md)
- [Histórico de alterações](CHANGELOG.md)

## Limitações da versão atual

A versão 1.0.0 possui algumas limitações previstas em seu escopo inicial:

- Armazenamento de dados exclusivamente em memória.
- Os chamados são descartados ao encerrar a aplicação.
- Interface disponível somente pelo terminal.
- Ausência de autenticação e controle de acesso.
- Ausência de integração com banco de dados.
- Testes realizados manualmente.

Essas limitações serão abordadas gradualmente nas próximas versões do projeto.

## Roadmap

### v1.0.0 — Sistema funcional em Java

- [x] Planejamento e levantamento de requisitos
- [x] Modelagem UML
- [x] Implementação das classes
- [x] Desenvolvimento do menu interativo
- [x] Implementação das regras de negócio
- [x] Validação de entradas e tratamento de exceções
- [x] Testes de homologação

### v1.1.0 — Qualidade de código

- [ ] Refatoração da classe Main
- [ ] Redução de código duplicado
- [ ] Implementação de Enum
- [ ] Testes automatizados com JUnit
- [ ] Melhorias na organização do código

### v1.2.0 — Persistência de dados

- [ ] Modelagem de banco de dados
- [ ] Integração com MySQL
- [ ] Conexão com JDBC
- [ ] Persistência dos chamados

### v2.0.0 — Backend e API REST

- [ ] Implementação com Spring Boot
- [ ] Desenvolvimento de API REST
- [ ] Arquitetura em camadas
- [ ] Autenticação e controle de acesso

### v3.0.0 — Sistema web

- [ ] Desenvolvimento da interface web
- [ ] HTML, CSS e JavaScript
- [ ] Integração entre frontend e backend
- [ ] Utilização de Docker

O roadmap poderá sofrer alterações conforme a evolução técnica e os requisitos do projeto.

## Autor

**Bruno S. Shrerdes**

Estudante de Análise e Desenvolvimento de Sistemas e profissional da área de Tecnologia da Informação, direcionando meus estudos para o desenvolvimento de software.

Projeto autoral — **TechnoBru**.

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/brunoshrerdes)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/bruno-shrerdes/)
