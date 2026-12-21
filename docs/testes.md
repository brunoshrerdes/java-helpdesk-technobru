# Documentação de Testes

**Projeto:** TechnoBru Help Desk  
**Versão:** 2.0.0-SNAPSHOT  
**Autor:** Bruno S. Shrerdes  
**Última atualização:** 21/12/2026

## 1. Estratégia de testes

O projeto utiliza testes automatizados para validar
as regras de negócio, a camada de serviço,
a API REST e a persistência de chamados no MySQL.

| Classe | Tipo | Responsabilidade |
|---|---|---|
| ChamadoTest | Unitário | Validação de atributos, criação de chamados e transições de status. |
| GerenciadorChamadosTest | Unitário | Validação das operações de gerenciamento. |
| ChamadoControllerTest | API REST | Validação dos endpoints, respostas JSON e códigos HTTP. |
| GerenciadorChamadosIntegracaoTest | Integração | Validação da persistência com MySQL real. |

O ChamadoDAOFake simula a persistência em memória,
permitindo executar os testes unitários sem conexão
com o banco de dados.

## 2. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| JUnit | Criação e execução de testes automatizados. |
| Mockito | Simulação de dependências. |
| MockMvc | Testes de requisições HTTP da API REST. |
| Maven Surefire | Execução dos testes unitários e da API. |
| Maven Failsafe | Execução e verificação dos testes de integração. |
| MySQL | Ambiente real de persistência para testes de integração. |

## 3. Resultados históricos

| Versão | Categoria | Aprovados | Falhas |
|---|---|---:|---:|
| 1.0.0 | Testes manuais | 35/35 | 0 |
| 1.1.0 | Testes unitários | 30/30 | 0 |
| 1.2.0 | Testes unitários | 37/37 | 0 |
| 1.2.0 | Testes de integração | 10/10 | 0 |
| 2.0.0-SNAPSHOT | Suíte automatizada completa | 58/58 | 0 |

## 4. Suíte automatizada atual

| Classe | Quantidade |
|---|---:|
| ChamadoTest | 27 |
| GerenciadorChamadosTest | 10 |
| ChamadoControllerTest | 11 |
| GerenciadorChamadosIntegracaoTest | 10 |
| **Total** | **58** |

Em 19/12/2026, a suíte completa de 58 testes
foi aprovada sem falhas.

Em 20/12/2026, após a implementação do DTO de resposta,
os 48 testes executados pelo Surefire foram novamente
aprovados sem falhas, erros ou testes ignorados.

Os 10 testes de integração não foram reexecutados
nessa última rodada.

## 5. Pré-requisitos

- JDK 21 ou versão compatível.
- Apache Maven.
- MySQL Server para os testes de integração.

As dependências são gerenciadas pelo Maven.
Não é necessário baixar manualmente os arquivos JAR.

## 6. Executar testes unitários e da API

No PowerShell, a partir da raiz do projeto:

```powershell
mvn clean test
```

O comando executa 48 testes, sem incluir os testes
de integração com o MySQL.

Para executar somente os testes do controller:

```powershell
mvn "-Dtest=ChamadoControllerTest" test
```

## 7. Executar a suíte completa

Preparar o banco exclusivo technobru_helpdesk_test
com a tabela chamados compatível com o esquema da aplicação.

O usuário technobru_test deve possuir permissões
SELECT, INSERT, UPDATE e DELETE somente na tabela de testes.

**Atenção:** os testes excluem os registros do banco
de testes antes e após cada cenário.

A classe de integração verifica as variáveis de ambiente,
o banco selecionado e a identidade da conexão
antes de executar a limpeza.

Configurar as variáveis de ambiente:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/technobru_helpdesk_test"
$env:DB_USER = "technobru_test"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Senha do MySQL de testes" -AsSecureString)).Password
```

Executar a suíte completa no mesmo terminal:

```powershell
mvn clean verify "-Pintegracao"
```

Resultados esperados:

- Surefire: 48 testes.
- Failsafe: 10 testes.
- Total: 58 testes.
- BUILD SUCCESS.

Ao finalizar, remover as credenciais de teste da sessão:

```powershell
Remove-Item Env:DB_URL, Env:DB_USER, Env:DB_PASSWORD
```

## 8. Relatórios de testes

Os relatórios são gerados automaticamente pelo Maven.

| Diretório | Conteúdo |
|---|---|
| target/surefire-reports/ | Testes unitários e da API |
| target/failsafe-reports/ | Testes de integração |

O diretório target não deve ser versionado.

## 9. Validação manual da API

A API também foi validada manualmente utilizando
PowerShell, navegador, Swagger e MySQL Workbench.

| Cenário | Resultado esperado |
|---|---|
| Cadastro válido | HTTP 201 |
| Listagem de chamados | HTTP 200 |
| Consulta por ID existente | HTTP 200 |
| Consulta de chamado inexistente | HTTP 404 |
| Cadastro inválido | HTTP 400 |
| Alteração válida de status | HTTP 204 |
| Transição inválida de status | HTTP 409 |
| Encerramento de chamado resolvido | HTTP 204 |

Falhas internas de banco de dados são simuladas
nos testes automatizados da API, com retorno HTTP 500.

## 10. Validação manual do frontend

- Inicialização da interface pelo Spring Boot.
- Alternância entre temas claro e escuro.
- Abertura do formulário de cadastro.
- Cadastro de chamados.
- Listagem de registros persistidos.
- Atualização dos indicadores do dashboard.
- Correção visual do formulário de cadastro.

## 11. Limitações e evolução

- Cobertura de código ainda não medida.
- Integração contínua ainda não implementada.
- Testes automatizados da interface web ainda não implementados.
- Testes de autenticação e permissões serão adicionados
  após a implementação dessas funcionalidades.
- A cobertura específica dos limites de tamanho dos campos
  deverá ser revisada.

A aprovação de todos os cenários executados não equivale
a 100% de cobertura de código.