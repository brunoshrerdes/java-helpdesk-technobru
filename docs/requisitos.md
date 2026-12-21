# Levantamento de Requisitos

**Projeto:** TechnoBru Help Desk  
**Autor:** Bruno S. Shrerdes  
**Versão de referência:** 2.0.0-SNAPSHOT  
**Última atualização:** 21/12/2026

## Objetivo e escopo

Gerenciar chamados técnicos, permitindo registrar, consultar e
acompanhar solicitações de suporte durante todo o ciclo de atendimento.

O sistema utiliza Java, Spring Boot, API REST, persistência em MySQL
via JDBC e interface web desenvolvida com HTML, CSS e JavaScript.

## Requisitos funcionais

| Código | Descrição | Situação |
|---|---|---|
| RF01 | Cadastrar chamados com título, solicitante, prioridade e descrição. | Implementado |
| RF02 | Listar os chamados cadastrados. | Implementado |
| RF03 | Consultar chamados por identificador único. | Implementado na API |
| RF04 | Alterar o status conforme as regras de transição. | Implementado na API |
| RF05 | Encerrar chamados resolvidos. | Implementado na API |
| RF06 | Preservar os chamados após o encerramento da aplicação. | Implementado |
| RF07 | Cadastrar e autenticar usuários. | Planejado |
| RF08 | Controlar o acesso conforme o perfil do usuário. | Planejado |
| RF09 | Disponibilizar painel web de gerenciamento de chamados. | Parcialmente implementado |
| RF10 | Exibir indicadores de chamados por status. | Implementado |
| RF11 | Permitir alternância entre tema claro e escuro. | Implementado |
| RF12 | Pesquisar e filtrar chamados pela interface web. | Planejado |
| RF13 | Exibir detalhes dos chamados pela interface web. | Planejado |
| RF14 | Alterar status e encerrar chamados pela interface web. | Planejado |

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
| RNF13 | Gerenciar dependências com Maven. | Implementado |
| RNF14 | Disponibilizar API REST com Spring Boot. | Implementado |
| RNF15 | Disponibilizar interface web responsiva. | Parcialmente implementado |
| RNF16 | Preparar a aplicação para execução com Docker e hospedagem. | Planejado |
| RNF17 | Documentar a API utilizando Swagger/OpenAPI. | Implementado |
| RNF18 | Separar modelos de negócio e contratos da API utilizando DTOs. | Implementado |
| RNF19 | Realizar testes automatizados dos endpoints da API. | Implementado |
| RNF20 | Medir cobertura de código. | Planejado |
| RNF21 | Automatizar a execução dos testes por integração contínua. | Planejado |

## Atores planejados

| Ator | Responsabilidade |
|---|---|
| Solicitante | Registrar e acompanhar seus próprios chamados. |
| Técnico | Atender chamados e atualizar seu status. |
| Administrador | Gerenciar usuários, permissões e chamados. |

Os perfis acima ainda não possuem autenticação nem controle
de acesso implementados.

## Limitações atuais

- Ausência de autenticação e autorização.
- Gerenciamento de usuários ainda não implementado.
- A interface web possui cadastro, listagem e dashboard.
- Consulta detalhada, filtros e gerenciamento de status
  pelo frontend ainda não implementados.
- Responsividade das telas ainda necessita de validação completa.
- Cobertura de código ainda não medida.
- Aplicação destinada ao ambiente local de desenvolvimento.

## Documentação complementar

- [Regras de negócio](regras-de-negocio.md)
- [Banco de dados](banco-de-dados.md)
- [Testes](testes.md)
- [Roadmap e apresentação do projeto](../README.md)
- [Histórico de versões](../CHANGELOG.md)