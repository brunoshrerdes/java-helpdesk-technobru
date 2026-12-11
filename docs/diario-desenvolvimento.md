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