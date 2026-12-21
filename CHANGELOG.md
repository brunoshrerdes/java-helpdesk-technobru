# Changelog

Alterações relevantes do TechnoBru Help Desk.

Baseado no [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/)
e no [Versionamento Semântico](https://semver.org/lang/pt-BR/).

## [Unreleased]

### Adicionado

- Gerenciamento de dependências e build utilizando Apache Maven.
- Integração do projeto com Spring Boot.
- API REST para gerenciamento de chamados técnicos.
- Endpoints de cadastro, listagem, consulta, alteração de status
  e encerramento de chamados.
- DTOs de requisição e resposta.
- Exceções personalizadas para regras de negócio.
- Tratamento global de exceções utilizando ProblemDetail.
- Documentação interativa da API com Swagger/OpenAPI.
- Onze testes da API REST utilizando MockMvc e Mockito.
- Perfil Maven para execução dos testes de integração.
- Interface web desenvolvida com HTML5, CSS3 e JavaScript.
- Dashboard com indicadores de atendimento.
- Alternância entre tema claro e escuro.
- Armazenamento da preferência de tema no navegador.
- Listagem de chamados integrada à API REST.
- Formulário de cadastro de chamados.

### Alterado

- Reorganização dos pacotes para br.com.technobru.helpdesk.
- Adequação da arquitetura ao Spring Boot.
- Configuração da injeção de dependência pelo Spring.
- Migração da compilação manual para o Maven.
- Separação dos modelos de negócio e contratos da API.
- Atualização dos testes unitários e de integração existentes.
- Separação da execução dos testes por Surefire e Failsafe.
- Atualização da versão para 2.0.0-SNAPSHOT.
- Antecipação do desenvolvimento da interface web no roadmap.

### Corrigido

- Inconsistências de pacotes e imports após a reorganização
  da estrutura Java.
- Retorno HTTP inadequado para erros de validação
  e transições inválidas de status.
- Configuração do Mockito como agente Java
  para execução dos testes.
- Ausência de DTO específico para respostas da API.

### Validação

- Suíte completa de 58 testes automatizados aprovada:
  37 testes unitários, 11 testes da API e
  10 testes de integração com MySQL.
- Reexecução de 48 testes após a implementação
  do DTO de resposta, sem falhas.
- Validação manual dos cinco endpoints da API REST.
- Validação do funcionamento do Swagger/OpenAPI.
- Validação manual do dashboard, dos temas claro e escuro
  e do cadastro de chamados pelo frontend.

## [1.2.0]

### Adicionado

- Integração com MySQL utilizando JDBC e MySQL Connector/J.
- Camada DAO para cadastro, consulta e atualização de chamados.
- Configuração de credenciais por variáveis de ambiente
  e usuário com privilégios limitados.
- Injeção de dependência e implementação Fake
  para testes unitários.
- Banco exclusivo para testes de integração,
  com validação do ambiente e limpeza automática.
- Sete novos testes unitários e dez testes de integração.

### Alterado

- Substituição do armazenamento em memória pela persistência
  no MySQL.
- Geração de identificadores pelo banco de dados,
  sem exigência de sequência sem lacunas.
- Adequação dos construtores, validações de atributos
  e tratamento de exceções.
- Adaptação dos testes existentes e simplificação
  da documentação.

### Removido

- Geração manual de IDs e classes temporárias de teste JDBC.

### Validação

- 47 testes automatizados aprovados
  (37 unitários e 10 de integração),
  antes das últimas alterações nas validações de tamanho.
- 15 testes funcionais manuais e teste de persistência aprovados.

## [1.1.0] - 2026-12-13

### Adicionado

- Enums para prioridade e status dos chamados.
- Testes unitários automatizados com JUnit
  e documentação de execução.

### Alterado

- Refatoração do menu, centralização das validações
  e melhoria do tratamento de exceções.
- Padronização das transições de status
  e adoção de EM_ATENDIMENTO.
- Atualização da documentação, diagramas UML e .gitignore.

### Corrigido

- Configuração dos pacotes e versionamento
  dos arquivos de teste.

### Validação

- 30 testes unitários aprovados, sem falhas.

## [1.0.0] - 2026-12-12

### Adicionado

- Primeira versão funcional em Java,
  com menu interativo e armazenamento em memória.
- Cadastro, listagem, consulta, alteração de status
  e encerramento de chamados.
- Validação de entradas, regras de negócio
  e tratamento de exceções.
- Documentação inicial de requisitos, modelagem UML
  e instruções de execução.

### Corrigido

- Falhas na leitura de entradas, validação de atributos
  e escopo de variáveis.

### Validação

- 35 testes manuais aprovados.