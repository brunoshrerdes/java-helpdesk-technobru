# TechnoBru Help Desk

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.3-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-25A162?style=flat-square&logo=junit5&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=flat-square&logo=swagger&logoColor=black)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black)
![Versão](https://img.shields.io/badge/Versão-2.0.0--SNAPSHOT-blue?style=flat-square)

## Sobre o projeto

O TechnoBru Help Desk é um sistema de gerenciamento de chamados técnicos, desenvolvido em Java com Spring Boot, MySQL e interface web integrada a uma API REST.

Projeto autoral desenvolvido durante minha formação em Análise e Desenvolvimento de Sistemas, aplicando conceitos de engenharia de software, programação orientada a objetos, arquitetura em camadas, bancos de dados e testes automatizados.

O projeto nasceu como uma aplicação Java executada pelo terminal e evoluiu progressivamente para uma aplicação web.

> Atualmente em desenvolvimento na branch `develop`. A última versão estável é a v1.2.0, disponível na branch `main`.

## Funcionalidades

### Backend

- Cadastro de chamados técnicos.
- Listagem e consulta de chamados por ID.
- Classificação por prioridade: alta, média e baixa.
- Alteração de status e encerramento de chamados.
- Validação de dados e regras de negócio.
- Persistência de dados no MySQL.
- API REST com DTOs de requisição e resposta.
- Tratamento global de exceções.
- Documentação interativa com Swagger/OpenAPI.

### Frontend

- Dashboard com indicadores de atendimento.
- Listagem de chamados integrada à API REST.
- Formulário de cadastro de chamados.
- Atualização automática dos indicadores após cadastro.
- Alternância entre tema claro e escuro.
- Armazenamento da preferência de tema no navegador.
- Layout responsivo inicial.

### Ciclo de atendimento

ABERTO → EM_ATENDIMENTO → RESOLVIDO → ENCERRADO

O sistema impede transições inválidas e a reabertura de chamados encerrados.

## Interface do sistema

### Dashboard — Tema claro

![Dashboard claro](docs/images/dashboard-light.png)

### Dashboard — Tema escuro

![Dashboard escuro](docs/images/dashboard-dark.png)

### Cadastro de chamados

![Cadastro](docs/images/cadastro-chamado.png)

### Documentação da API — Swagger/OpenAPI

![Swagger API](docs/images/swagger-api.png)

## Tecnologias utilizadas

| Categoria | Tecnologias |
|---|---|
| Backend | Java, Spring Boot, Spring MVC |
| Frontend | HTML5, CSS3, JavaScript |
| Banco de dados | MySQL, JDBC, MySQL Connector/J |
| API | REST, JSON, Swagger/OpenAPI |
| Testes | JUnit, Mockito, MockMvc |
| Build e dependências | Maven |
| Versionamento | Git, GitHub |
| Modelagem | UML |

## Arquitetura

O sistema utiliza arquitetura em camadas, separação de responsabilidades, injeção de dependência, padrão DAO, encapsulamento, enums e consultas SQL parametrizadas.

```mermaid
flowchart TD
    F["Frontend - HTML, CSS e JavaScript"]
    C["Controller - API REST"]
    DTO["DTOs"]
    S["Service - Regras de negócio"]
    M["Model"]
    D["DAO - Persistência"]
    CB["ConexaoBanco"]
    DB[("MySQL")]
    E["Tratamento global de exceções"]

    F -->|HTTP e JSON| C
    C --> DTO
    C --> S
    S --> M
    S --> D
    D --> M
    D --> CB
    CB --> DB
    C -.-> E
    S -.-> E
```

## Estrutura do projeto

```text
java-helpdesk-technobru/
├── database/
│   └── schema.sql
├── docs/
│   └── uml/
├── src/
│   ├── main/
│   │   ├── java/br/com/technobru/helpdesk/
│   │   │   ├── cli/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dao/
│   │   │   ├── dto/
│   │   │   ├── exception/
│   │   │   ├── model/
│   │   │   ├── service/
│   │   │   └── HelpDeskApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   └── index.html
│   │       └── application.properties
│   └── test/
│       └── java/
├── pom.xml
├── CHANGELOG.md
└── README.md
```

## Como executar

### Pré-requisitos

- JDK 21 ou versão compatível com o projeto.
- Apache Maven.
- MySQL Server.
- Git.

As dependências Java são gerenciadas pelo Maven, não sendo necessário baixar arquivos JAR manualmente.

### 1. Clonar o repositório

Para acessar a versão em desenvolvimento:

```powershell
git clone --branch develop https://github.com/brunoshrerdes/java-helpdesk-technobru.git
cd java-helpdesk-technobru
```

### 2. Configurar o banco de dados

Execute o arquivo `database/schema.sql` no MySQL Workbench utilizando uma conta administrativa.

Crie um usuário específico para a aplicação, caso ainda não exista:

```sql
CREATE USER 'technobru_app'@'localhost'
IDENTIFIED BY 'SUA_SENHA';

GRANT SELECT, INSERT, UPDATE
ON technobru_helpdesk.chamados
TO 'technobru_app'@'localhost';
```

Substitua a senha de exemplo por uma senha própria.

### 3. Configurar as variáveis de ambiente

No Windows PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/technobru_helpdesk"
$env:DB_USER = "technobru_app"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Senha do MySQL" -AsSecureString)).Password
```

As credenciais não devem ser versionadas no GitHub.

### 4. Inicializar a aplicação

No mesmo terminal:

```powershell
mvn spring-boot:run
```

### 5. Acessar a aplicação

| Recurso | Endereço |
|---|---|
| Interface web | http://localhost:8080/ |
| Swagger UI | http://localhost:8080/swagger-ui/index.html |
| Especificação OpenAPI | http://localhost:8080/v3/api-docs |
| API de chamados | http://localhost:8080/chamados |

## API REST

| Método | Endpoint | Descrição | Sucesso |
|---|---|---|---|
| GET | `/chamados` | Listar chamados | 200 OK |
| GET | `/chamados/{id}` | Consultar chamado | 200 OK |
| POST | `/chamados` | Cadastrar chamado | 201 Created |
| PATCH | `/chamados/{id}/status` | Alterar status | 204 No Content |
| PATCH | `/chamados/{id}/encerrar` | Encerrar chamado | 204 No Content |

### Exemplo de cadastro

```json
{
  "titulo": "Computador não liga",
  "solicitante": "Bruno",
  "prioridade": "ALTA",
  "descricao": "Computador não apresenta sinal de energia."
}
```

### Tratamento de erros

| Código HTTP | Situação |
|---|---|
| 400 Bad Request | Dados inválidos |
| 404 Not Found | Chamado não encontrado |
| 409 Conflict | Transição de status inválida |
| 500 Internal Server Error | Falha interna |

Os erros da API são representados por objetos ProblemDetail.

## Testes automatizados

| Categoria | Quantidade |
|---|---:|
| Testes do Model | 27 |
| Testes do Service | 10 |
| Testes do Controller | 11 |
| Testes de integração com MySQL | 10 |
| **Total** | **58** |

A suíte completa de 58 testes já foi aprovada.
Após a implementação do DTO de resposta, os 48 testes executados pelo Surefire foram novamente aprovados.

### Testes unitários e da API

```powershell
mvn clean test
```

### Testes completos, incluindo integração

```powershell
mvn clean verify "-Pintegracao"
```

Os testes de integração exigem um banco e um usuário exclusivos de testes, pois realizam a limpeza automática dos registros.

**Não execute os testes de integração utilizando um banco de produção ou contendo dados importantes.**

Consulte [a documentação de testes](docs/testes.md) para informações adicionais.

## Documentação

- [Requisitos](docs/requisitos.md)
- [Regras de negócio](docs/regras-de-negocio.md)
- [Banco de dados](docs/banco-de-dados.md)
- [Testes](docs/testes.md)
- [Diagramas UML](docs/uml/)
- [Histórico de alterações](CHANGELOG.md)

## Roadmap

### Versões

| Versão | Objetivo | Situação |
|---|---|---|
| v1.0.0 | Sistema Java em terminal | Concluída |
| v1.1.0 | Qualidade de código e testes | Concluída |
| v1.2.0 | Persistência com JDBC e MySQL | Concluída |
| v2.0.0 | Aplicação web com Spring Boot | Em desenvolvimento |

### Próximas implementações

- [ ] Filtros e pesquisa de chamados.
- [ ] Detalhamento de chamados.
- [ ] Gerenciamento de status pelo frontend.
- [ ] Gerenciamento de usuários.
- [ ] Autenticação com Spring Security.
- [ ] Controle de permissões.
- [ ] Cobertura de testes com JaCoCo.
- [ ] Integração contínua com GitHub Actions.
- [ ] Docker e implantação.

## Segurança

O sistema encontra-se em desenvolvimento e ainda não possui autenticação ou autorização de usuários.

A execução deve permanecer restrita ao ambiente local durante esta etapa.

As credenciais do banco de dados são configuradas externamente por variáveis de ambiente.

## Autor

**Bruno S. Shrerdes**

Estudante de Análise e Desenvolvimento de Sistemas, com experiência profissional em suporte técnico e foco em desenvolvimento de software.

[GitHub](https://github.com/brunoshrerdes)