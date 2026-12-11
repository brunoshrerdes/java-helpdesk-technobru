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