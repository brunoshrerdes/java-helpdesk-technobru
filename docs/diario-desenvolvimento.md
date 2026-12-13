# Diário de Desenvolvimento — TechnoBru Help Desk

## 09/12/2026 — Planejamento e estruturação inicial do projeto

### Atividades desenvolvidas

- Definição da identidade e do nome do projeto TechnoBru Help Desk.
- Definição do objetivo e do escopo inicial do sistema.
- Levantamento dos requisitos funcionais e não funcionais.
- Elaboração das regras de negócio.
- Definição dos perfis de usuários: Solicitante, Técnico e Administrador.
- Modelagem dos diagramas UML utilizando o Lucidchart:
  - Diagrama de casos de uso.
  - Diagrama de classes.
  - Diagrama de atividades.
  - Diagrama de estados.
- Definição do ciclo de vida dos chamados: ABERTO, EM ANDAMENTO, RESOLVIDO e ENCERRADO.
- Criação do repositório java-helpdesk-technobru no GitHub.
- Configuração do ambiente de desenvolvimento no VS Code.
- Organização da estrutura de pastas e arquivos do projeto.
- Configuração do arquivo .gitignore.
- Realização dos primeiros commits de documentação e configuração.
- Início da implementação da classe Chamado.

### Conceitos aplicados

- Engenharia de software.
- Levantamento e análise de requisitos.
- Modelagem de sistemas utilizando UML.
- Regras de negócio.
- Planejamento de software.
- Programação orientada a objetos (POO).
- Separação de responsabilidades.
- Controle de versão utilizando Git e GitHub.
- Documentação técnica.

### Decisões técnicas

A primeira versão do sistema será desenvolvida utilizando Java puro, com interação pelo terminal e armazenamento dos dados em memória.

A estrutura inicial do sistema será dividida em três classes principais:

- **Chamado:** representação dos dados e comportamentos de um chamado.
- **GerenciadorChamados:** gerenciamento, armazenamento e busca dos chamados.
- **Main:** interação entre o sistema e o usuário.

O desenvolvimento será realizado de maneira incremental, priorizando o aprendizado, a organização do código e a aplicação de boas práticas de programação.

Em versões futuras, pretende-se implementar persistência de dados com MySQL, API REST com Spring Boot, interface web e utilização do Docker.

### Próxima etapa

Desenvolver a classe Chamado, implementando seus atributos, construtor, getters, setters, validações e regras de negócio relacionadas ao ciclo de vida dos chamados.

---

## 10/12/2026 — Implementação da classe Chamado

### Atividades desenvolvidas

- Implementação dos atributos e do construtor da classe Chamado.
- Aplicação do encapsulamento utilizando atributos privados.
- Implementação de getters e setters.
- Validação dos atributos obrigatórios.
- Validação das prioridades permitidas.
- Implementação do ciclo de vida dos chamados.
- Implementação do método de encerramento de chamados.
- Lançamento e tratamento de exceções.
- Realização de testes de funcionamento.

### Conceitos aplicados

- Programação orientada a objetos (POO).
- Encapsulamento.
- Construtores, atributos e métodos.
- Argumentos e parâmetros.
- Modificadores de acesso public e private.
- Operadores lógicos e avaliação de curto-circuito.
- Tratamento de exceções com try, catch e throw.
- Princípio DRY (Don't Repeat Yourself).
- Guard Clause (cláusula de guarda).
- Separação de responsabilidades.

### Decisões técnicas

A classe Chamado será responsável pelo armazenamento dos dados e pela validação de suas próprias regras de negócio. A interação com o usuário e a exibição das informações permanecerão na classe Main.

### Próxima etapa

Implementar a classe GerenciadorChamados, utilizando coleções para armazenar e gerenciar múltiplos chamados em memória.

--

## 11/12/2026 — Implementação da classe GerenciadorChamados

### Atividades desenvolvidas

- Implementação da classe GerenciadorChamados.
- Armazenamento de múltiplos chamados em memória utilizando ArrayList.
- Implementação da geração automática e sequencial de IDs.
- Implementação do cadastro de chamados.
- Implementação da listagem de chamados.
- Implementação da busca de chamados por ID.
- Implementação da alteração de status e encerramento pelo gerenciador.
- Refatoração da listagem para separar a apresentação dos dados das regras de negócio.
- Implementação da cópia superficial da coleção para proteger sua estrutura original.
- Realização de testes de integração entre as classes.
- Validação da preservação da sequência de IDs após tentativas de cadastro inválidas.

### Conceitos aplicados

- Coleções em Java.
- ArrayList e Generics.
- Laço de repetição for-each.
- Referências de objetos.
- Retorno de objetos e coleções.
- Cópia superficial (Shallow Copy).
- Encapsulamento de coleções.
- Comunicação entre classes.
- Reutilização de métodos.
- Refatoração de código.
- Separação de responsabilidades.
- Propagação e tratamento de exceções.
- Testes de integração.

### Decisões técnicas

A classe GerenciadorChamados será responsável pelo armazenamento, cadastro, busca e gerenciamento dos chamados.

A classe Chamado continuará responsável pela validação de seus atributos e pelo controle de suas regras de negócio.

A classe Main será responsável pela interação com o usuário, exibição das informações e tratamento das exceções.

O armazenamento continuará sendo realizado em memória durante a primeira versão do sistema.

### Próxima etapa

Desenvolver um menu interativo no terminal utilizando Scanner, estruturas de repetição e estruturas condicionais, permitindo que o usuário opere o sistema sem modificar o código-fonte.

---

## 12/12/2026 — Refatoração parcial, homologação e documentação

### Objetivo

Finalizar o desenvolvimento da primeira versão funcional do TechnoBru Help Desk, validar suas funcionalidades e preparar o projeto para publicação.

### Atividades realizadas

- Revisão da implementação da classe Main.
- Identificação de trechos de código duplicados.
- Criação do método auxiliar exibirChamado().
- Reutilização do método nas funcionalidades de listagem e busca por ID.
- Correção de problemas relacionados ao escopo de variáveis.
- Revisão das validações e do tratamento de exceções.
- Realização de 35 testes manuais de homologação.
- Verificação da integridade dos dados durante a execução.
- Validação das regras de transição de status.
- Atualização do diagrama de classes UML.
- Atualização do README.md.
- Validação dos comandos de compilação e execução pelo terminal.
- Envio da versão atualizada do código-fonte ao GitHub.

### Conhecimentos adquiridos

- Refatoração de código.
- Criação e reutilização de métodos auxiliares.
- Objetos como parâmetros de métodos.
- Escopo de variáveis.
- Referências de objetos.
- Princípio DRY (Don't Repeat Yourself).
- Testes de regressão.
- Homologação de software.
- Gerenciamento de escopo.
- Preparação de uma versão para lançamento.

### Resultado da homologação

| Categoria | Testes realizados | Aprovados |
|---|---:|---:|
| Menu principal | 5 | 5 |
| Cadastro de chamados | 7 | 7 |
| Listagem e busca | 6 | 6 |
| Alteração de status | 6 | 6 |
| Encerramento de chamados | 6 | 6 |
| Integridade dos dados e encerramento | 5 | 5 |
| **Total** | **35** | **35** |

Todos os cenários previstos no plano de homologação foram aprovados nos testes manuais.

### Decisões técnicas

Foi definido que a primeira versão do sistema será disponibilizada utilizando Java puro, sem frameworks e com armazenamento de dados em memória.

A refatoração completa da classe Main foi adiada para uma versão futura, priorizando a entrega de um sistema funcional e compatível com o nível atual de conhecimento técnico.

Essa decisão permite manter o desenvolvimento incremental do projeto, evitando o aumento desnecessário da complexidade nesta primeira etapa.

As melhorias relacionadas à redução de código duplicado, utilização de Enum e implementação de testes automatizados serão consideradas nas próximas versões.

### Resultado

A primeira versão funcional do TechnoBru Help Desk foi concluída e homologada nos cenários de teste definidos.

O sistema encontra-se em fase de preparação para o lançamento da versão v1.0.0 no GitHub.

### Próximas atividades

- Atualizar o CHANGELOG.md.
- Revisar a documentação final.
- Consolidar as alterações no repositório.
- Criar a tag v1.0.0.
- Publicar a primeira Release no GitHub.

---

## 13/12/2026 — Melhorias estruturais e implementação de testes automatizados

### Objetivo

Iniciar o desenvolvimento da versão v1.1.0 do TechnoBru Help Desk, aprimorando a organização do código, a segurança dos tipos de dados, o tratamento de exceções e a confiabilidade das regras de negócio antes da integração com banco de dados.

### Atividades desenvolvidas

#### Versionamento

- Consolidação da versão v1.0.0 como primeira versão estável do sistema.
- Criação da branch develop para o desenvolvimento de novas funcionalidades e melhorias.
- Separação entre a versão estável e a versão em desenvolvimento.
- Organização dos commits de acordo com suas responsabilidades.

#### Melhorias nas classes de modelo e serviço

- Criação do Enum Prioridade.
- Criação do Enum Status.
- Substituição das Strings de prioridade e status por tipos enumerados.
- Alteração da nomenclatura EM ANDAMENTO para EM ATENDIMENTO.
- Adequação dos atributos, construtores e métodos aos novos tipos.
- Revisão das regras de transição de status.
- Aprimoramento do tratamento de exceções.
- Personalização das mensagens de erro.

#### Refatoração da classe Main

- Identificação de trechos de código repetidos.
- Centralização da leitura e validação de números inteiros.
- Criação do método auxiliar lerInteiro().
- Criação do método converterPrioridade().
- Extração das funcionalidades do menu para métodos específicos:
  - cadastrarChamado().
  - listarChamados().
  - buscarChamado().
  - alterarStatus().
  - encerrarChamado().
- Simplificação do método main().
- Melhoria da legibilidade e organização do código.
- Formatação dos status para apresentação no terminal.
- Realização de testes manuais após as alterações.

#### Implementação de testes automatizados

- Configuração do JUnit no Visual Studio Code.
- Organização das dependências externas na pasta lib.
- Criação da pasta test.
- Configuração dos pacotes das classes de teste.
- Implementação da classe ChamadoTest.
- Implementação da classe GerenciadorChamadosTest.
- Criação de métodos auxiliares para preparação dos testes.
- Implementação de 30 testes unitários automatizados.
- Execução e aprovação dos testes das duas classes.
- Atualização do arquivo .gitignore para evitar o versionamento das dependências externas.

#### Documentação técnica

- Atualização do levantamento de requisitos.
- Atualização das regras de negócio.
- Criação do documento testes.md.
- Registro dos cenários e resultados dos testes automatizados.
- Atualização do diário de desenvolvimento.

### Conhecimentos adquiridos e conceitos aplicados

- Tipos enumerados (Enum).
- Segurança de tipos (Type Safety).
- Conversão de Strings para Enums utilizando valueOf().
- Utilização dos métodos name(), replace(), trim() e toUpperCase().
- Tratamento e propagação de exceções.
- Extração e reutilização de métodos.
- Princípio DRY (Don't Repeat Yourself).
- Separação de responsabilidades.
- Refatoração de código.
- Expressões lambda.
- Testes unitários automatizados.
- Framework JUnit.
- Anotação @Test.
- Anotação @BeforeEach.
- Método assertEquals().
- Método assertThrows().
- Método assertTrue().
- Isolamento e independência dos testes.
- Testes de regressão.
- Gerenciamento manual de dependências.
- Organização de branches.
- Versionamento semântico (Semantic Versioning).
- Convenções de mensagens de commit (Conventional Commits).

### Resultado dos testes automatizados

| Categoria | Testes realizados | Aprovados |
|---|---:|---:|
| Criação de chamados | 2 | 2 |
| Validação de atributos | 9 | 9 |
| Alteração de atributos | 2 | 2 |
| Transições de status | 7 | 7 |
| Cadastro e geração de identificadores | 3 | 3 |
| Busca e listagem | 4 | 4 |
| Alteração e encerramento pelo gerenciador | 3 | 3 |
| **Total** | **30** | **30** |

Todos os testes automatizados foram aprovados durante as execuções individuais das classes de teste.

A aprovação dos cenários demonstra que os comportamentos avaliados estão funcionando conforme o esperado, sem representar uma garantia de cobertura integral do código-fonte.

### Dificuldades encontradas e soluções aplicadas

| Dificuldade | Solução |
|---|---|
| Conversão de entradas do usuário para Enums. | Utilização de valueOf() e tratamento de IllegalArgumentException. |
| Apresentação do status EM_ATENDIMENTO no terminal. | Utilização dos métodos name() e replace(). |
| Repetição das validações numéricas. | Criação do método reutilizável lerInteiro(). |
| Crescimento da complexidade da classe Main. | Extração das funcionalidades para métodos específicos. |
| Configuração inicial do JUnit. | Instalação e configuração da biblioteca de testes no VS Code. |
| Incompatibilidade na declaração do pacote das classes de teste. | Adequação da declaração package à estrutura reconhecida pelo projeto. |
| Identificação dos comandos de execução dos testes. | Utilização dos recursos do Test Runner for Java. |

### Decisões técnicas

Foi definido que a versão v1.1.0 será destinada à consolidação das principais melhorias estruturais e à implementação de testes automatizados, preservando as funcionalidades existentes na versão anterior.

Também foi estabelecida uma estratégia de desenvolvimento incremental orientada à entrega de um sistema completo.

A prioridade das próximas versões será a implementação das tecnologias essenciais para o funcionamento de uma aplicação web, incluindo:

- MySQL.
- JDBC.
- Maven.
- Spring Boot.
- API REST.
- HTML, CSS e JavaScript.
- Autenticação e controle de permissões.
- Docker.

Refatorações complementares e melhorias estruturais mais avançadas serão realizadas posteriormente, evitando o refinamento prematuro do sistema.

As regras de negócio e os testes automatizados existentes deverão servir como referência durante a implementação das próximas tecnologias.

### Resultado

As melhorias estruturais previstas para a versão v1.1.0 foram implementadas.

O projeto passou a contar com tipos enumerados, validações reutilizáveis, melhor organização das funcionalidades e 30 testes unitários automatizados aprovados.

A versão encontra-se em fase de consolidação da documentação e preparação para lançamento.

### Próximas atividades

- Atualizar o diagrama de classes UML.
- Atualizar o diagrama de estados.
- Revisar o diagrama de atividades.
- Revisar o diagrama de casos de uso.
- Atualizar o CHANGELOG.md.
- Atualizar o README.md.
- Consolidar as alterações na branch develop.
- Integrar as alterações à branch main.
- Criar a tag v1.1.0.
- Publicar a Release v1.1.0 no GitHub.
- Iniciar a modelagem do banco de dados MySQL.
- Implementar a persistência dos chamados utilizando JDBC.