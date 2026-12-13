# Levantamento de Requisitos

**Projeto:** TechnoBru Help Desk

**Versão:** 1.1.0

**Autor:** Bruno S. Shrerdes

**Data de criação:** 09/12/2026

**Última atualização:** 13/12/2026

## 1. Objetivo

Desenvolver um sistema de gerenciamento de chamados técnicos que permita registrar, consultar e acompanhar solicitações de suporte, centralizando as informações e facilitando a organização dos atendimentos.

O projeto possui uma abordagem de desenvolvimento incremental, permitindo a implementação gradual de novas funcionalidades, tecnologias e melhorias estruturais.

## 2. Escopo atual

A versão 1.1.0 contempla um sistema desenvolvido em Java, com interface no terminal e armazenamento temporário dos dados em memória.

O sistema possui:

- Cadastro, consulta e gerenciamento de chamados técnicos.
- Classificação dos chamados por prioridade.
- Controle do ciclo de vida dos chamados.
- Validação dos dados de entrada.
- Tratamento de exceções com mensagens personalizadas.
- Separação de responsabilidades entre as classes.
- Métodos reutilizáveis para leitura e validação de informações.
- Testes unitários automatizados com JUnit.

## 3. Requisitos funcionais

| Código | Descrição |
|---|---|
| RF01 | Cadastrar chamados técnicos, informando título, solicitante, prioridade e descrição. |
| RF02 | Listar os chamados cadastrados e suas respectivas informações. |
| RF03 | Consultar chamados pelo identificador único. |
| RF04 | Alterar o status de um chamado, respeitando as regras de transição estabelecidas. |
| RF05 | Encerrar chamados que estejam com o status RESOLVIDO. |

## 4. Requisitos não funcionais

| Código | Descrição |
|---|---|
| RNF01 | Utilizar Java como linguagem principal. |
| RNF02 | Aplicar conceitos de programação orientada a objetos. |
| RNF03 | Manter o código organizado e documentado. |
| RNF04 | Utilizar Git e GitHub para versionamento. |
| RNF05 | Disponibilizar uma interface de terminal simples e intuitiva. |
| RNF06 | Utilizar Enums para representar as prioridades e os status dos chamados. |
| RNF07 | Disponibilizar testes unitários automatizados para validar as principais regras de negócio e operações do sistema. |
| RNF08 | Centralizar validações reutilizáveis e organizar as funcionalidades em métodos específicos. |
| RNF09 | Apresentar mensagens de erro claras ao usuário, utilizando tratamento de exceções. |

## 5. Funcionalidades futuras

- Integração com banco de dados MySQL.
- Persistência de dados utilizando JDBC.
- Gerenciamento de dependências com Maven.
- Desenvolvimento de backend utilizando Spring Boot.
- Desenvolvimento de API REST.
- Implementação de interface web utilizando HTML, CSS e JavaScript.
- Cadastro e autenticação de usuários.
- Controle de permissões.
- Implementação de painel de gerenciamento de chamados.
- Ampliação dos testes automatizados.
- Utilização de Docker.
- Hospedagem da aplicação.

## 6. Limitações da versão atual

- Os dados são armazenados exclusivamente em memória e são perdidos após o encerramento da aplicação.
- A interação com o sistema ocorre exclusivamente pelo terminal.
- Não existe integração com banco de dados.
- Não existe autenticação de usuários.
- Não existe controle de permissões.
- As dependências externas são configuradas manualmente.
- Os testes automatizados concentram-se nas classes de modelo e serviço.
- A interface do terminal é validada por meio de testes manuais.

Essas limitações serão tratadas progressivamente durante o desenvolvimento das próximas versões.

## 7. Planejamento de evolução

| Versão | Objetivo |
|---|---|
| v1.0.0 | Implementação inicial do sistema de gerenciamento de chamados via terminal. |
| v1.1.0 | Melhorias estruturais, Enums, tratamento de exceções e testes automatizados. |
| v1.2.0 | Integração com MySQL e persistência de dados utilizando JDBC. |
| v2.0.0 | Desenvolvimento do backend com Spring Boot e API REST. |
| v3.0.0 | Desenvolvimento da interface web e integração com o backend. |
| v3.1.0 | Autenticação, gerenciamento de usuários e controle de permissões. |
| v4.0.0 | Refinamento do sistema, ampliação dos testes, segurança, Docker e preparação para hospedagem. |

O planejamento poderá ser ajustado conforme a evolução do projeto e a identificação de novas necessidades.

## 8. Histórico de revisões

| Data | Versão | Descrição |
|---|---|---|
| 09/12/2026 | 0.1.0 | Levantamento inicial dos requisitos. |
| 13/12/2026 | 1.1.0 | Atualização dos requisitos conforme as melhorias estruturais, implementação dos Enums, tratamento de exceções e testes automatizados com JUnit. |