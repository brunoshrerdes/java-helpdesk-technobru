# Levantamento de Requisitos

**Projeto:** TechnoBru Help Desk  
**Autor:** Bruno S. Shrerdes  
**Versão de referência:** 1.2.0 (em finalização)  
**Última atualização:** 16/12/2026

## Objetivo e escopo

Gerenciar chamados técnicos, permitindo registrar, consultar e acompanhar solicitações de suporte durante todo o ciclo de atendimento.

A versão 1.2.0 utiliza Java, interface pelo terminal e persistência em MySQL via JDBC, com arquitetura em camadas e testes automatizados.

## Requisitos funcionais

| Código | Descrição | Situação |
|---|---|---|
| RF01 | Cadastrar chamados com título, solicitante, prioridade e descrição. | Implementado |
| RF02 | Listar os chamados cadastrados. | Implementado |
| RF03 | Consultar chamados por identificador único. | Implementado |
| RF04 | Alterar o status conforme as regras de transição. | Implementado |
| RF05 | Encerrar chamados resolvidos. | Implementado |
| RF06 | Preservar os chamados após o encerramento da aplicação. | Implementado |
| RF07 | Cadastrar e autenticar usuários. | Planejado |
| RF08 | Controlar o acesso conforme o perfil do usuário. | Planejado |
| RF09 | Disponibilizar painel web de gerenciamento de chamados. | Planejado |

## Requisitos não funcionais

| Código | Descrição | Situação |
|---|---|---|
| RNF01 | Utilizar Java como linguagem principal. | Implementado |
| RNF02 | Aplicar programação orientada a objetos. | Implementado |
| RNF03 | Manter código organizado e documentação objetiva. | Implementado |
| RNF04 | Utilizar Git e GitHub para versionamento. | Implementado |
| RNF05 | Disponibilizar interface de terminal simples. | Implementado |
| RNF06 | Representar prioridades e status por Enums. | Implementado |
| RNF07 | Validar regras de negócio com testes unitários. | Implementado |
| RNF08 | Centralizar validações e separar responsabilidades. | Implementado |
| RNF09 | Apresentar mensagens de erro claras e tratar exceções. | Implementado |
| RNF10 | Utilizar MySQL, JDBC e padrão DAO para persistência. | Implementado |
| RNF11 | Configurar credenciais por variáveis de ambiente, sem versionar senhas. | Implementado |
| RNF12 | Executar testes de integração em banco exclusivo para testes. | Implementado |
| RNF13 | Gerenciar dependências com Maven. | Planejado |
| RNF14 | Disponibilizar API REST com Spring Boot. | Planejado |
| RNF15 | Disponibilizar interface web responsiva. | Planejado |
| RNF16 | Preparar a aplicação para execução com Docker e hospedagem. | Planejado |

## Atores planejados

| Ator | Responsabilidade |
|---|---|
| Solicitante | Registrar e acompanhar seus chamados. |
| Técnico | Atender chamados e atualizar seu status. |
| Administrador | Gerenciar usuários, permissões e chamados. |

Os perfis acima ainda não possuem autenticação nem controle de acesso implementados.

## Limitações atuais

- Interface exclusivamente pelo terminal.
- Dependências configuradas manualmente.
- Ausência de autenticação e autorização.
- Interface de terminal validada manualmente; cobertura de código ainda não medida.

## Documentação complementar

- [Regras de negócio](regras-de-negocio.md)
- [Testes](testes.md)
- [Roadmap e apresentação do projeto](../README.md)
- [Histórico de versões](../CHANGELOG.md)
