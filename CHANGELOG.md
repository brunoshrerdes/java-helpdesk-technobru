# Changelog

Alterações relevantes do TechnoBru Help Desk.

Baseado no [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/) e no [Versionamento Semântico](https://semver.org/lang/pt-BR/).

## [Unreleased]

### Adicionado
- Integração com MySQL utilizando JDBC e MySQL Connector/J.
- Camada DAO para cadastro, consulta e atualização de chamados.
- Configuração de credenciais por variáveis de ambiente e usuário com privilégios limitados.
- Injeção de dependência e implementação Fake para testes unitários.
- Banco exclusivo para testes de integração, com validação do ambiente e limpeza automática.
- Sete novos testes unitários e dez testes de integração.

### Alterado
- Substituição do armazenamento em memória pela persistência no MySQL.
- Geração de identificadores pelo banco de dados, sem exigência de sequência sem lacunas.
- Adequação dos construtores, validações de atributos e tratamento de exceções.
- Adaptação dos testes existentes e simplificação da documentação.

### Removido
- Geração manual de IDs e classes temporárias de teste JDBC.

### Validação
- 47 testes automatizados aprovados (37 unitários e 10 de integração), antes das últimas alterações nas validações de tamanho; reexecução final pendente.
- 15 testes funcionais manuais e teste de persistência aprovados.

## [1.1.0] - 2026-12-13

### Adicionado
- Enums para prioridade e status dos chamados.
- Testes unitários automatizados com JUnit e documentação de execução.

### Alterado
- Refatoração do menu, centralização das validações e melhoria do tratamento de exceções.
- Padronização das transições de status e adoção de `EM_ATENDIMENTO`.
- Atualização da documentação, diagramas UML e `.gitignore`.

### Corrigido
- Configuração dos pacotes e versionamento dos arquivos de teste.

### Validação
- 30 testes unitários aprovados, sem falhas.

## [1.0.0] - 2026-12-12

### Adicionado
- Primeira versão funcional em Java, com menu interativo e armazenamento em memória.
- Cadastro, listagem, consulta, alteração de status e encerramento de chamados.
- Validação de entradas, regras de negócio e tratamento de exceções.
- Documentação inicial de requisitos, modelagem UML e instruções de execução.

### Corrigido
- Falhas na leitura de entradas, validação de atributos e escopo de variáveis.

### Validação
- 35 testes manuais aprovados.
