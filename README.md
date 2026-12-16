# TechnoBru Help Desk

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-007396?style=flat-square)
![JUnit](https://img.shields.io/badge/JUnit-25A162?style=flat-square&logo=junit5&logoColor=white)
![Versão](https://img.shields.io/badge/Versão-1.2.0--dev-blue?style=flat-square)

Sistema de gerenciamento de chamados técnicos desenvolvido em Java, com persistência de dados no MySQL, arquitetura em camadas e testes automatizados.

Projeto autoral desenvolvido durante minha formação em Análise e Desenvolvimento de Sistemas, com evolução planejada para uma aplicação web completa.

## Funcionalidades

- Cadastro, listagem e consulta de chamados por ID.
- Classificação por prioridade: alta, média e baixa.
- Alteração de status e encerramento de chamados.
- Validação de dados e tratamento de exceções.
- Persistência no MySQL com geração automática de IDs.

**Ciclo de atendimento:** ABERTO → EM_ATENDIMENTO → RESOLVIDO → ENCERRADO.

## Tecnologias e arquitetura

**Java · MySQL · JDBC · Connector/J · JUnit · Git · GitHub · UML**

O projeto aplica orientação a objetos, encapsulamento, enums, padrão DAO, injeção de dependência, consultas parametrizadas e configuração externa de credenciais.

```mermaid
flowchart LR
    M[Main] --> S[Service]
    S --> D[DAO]
    D --> C[ConexaoBanco]
    C --> B[(MySQL)]
    S --> E[Model]
    D --> E
```

| Diretório | Responsabilidade |
|---|---|
| `src/model/` | Entidades, enums e regras de negócio |
| `src/service/` | Coordenação das operações |
| `src/dao/` e `src/config/` | Acesso a dados e conexão JDBC |
| `test/` | Testes unitários e de integração |
| `database/` | Estrutura do banco de dados |
| `docs/` | Documentação técnica e diagramas UML |

## Como executar

**Pré-requisitos:** JDK compatível com as dependências, Git, MySQL Server 8.4 e MySQL Connector/J 26.10.0. Os comandos abaixo utilizam Windows PowerShell.

1. Clone o repositório:

```powershell
git clone https://github.com/brunoshrerdes/java-helpdesk-technobru.git
cd java-helpdesk-technobru
```

2. Execute [`database/schema.sql`](database/schema.sql) no MySQL Workbench com uma conta administrativa. Crie o usuário da aplicação, substituindo o exemplo de senha por uma senha própria:

```sql
CREATE USER 'technobru_app'@'localhost' IDENTIFIED BY 'SUA_SENHA';
GRANT SELECT, INSERT, UPDATE ON technobru_helpdesk.chamados
TO 'technobru_app'@'localhost';
```

Se o usuário já existir, não é necessário criá-lo novamente.

3. Baixe o [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) e coloque o arquivo JAR na pasta `lib/` (crie-a se necessário).

4. Configure as credenciais e execute no mesmo terminal:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/technobru_helpdesk"
$env:DB_USER = "technobru_app"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Senha do MySQL" -AsSecureString)).Password
javac -encoding UTF-8 -cp "lib/*" -d bin -sourcepath src src/Main.java
java -cp "bin;lib/*" Main
```

As credenciais não devem ser versionadas. As variáveis acima são válidas para a sessão do terminal.

## Testes e qualidade

| Categoria | Último resultado registrado |
|---|---:|
| Testes unitários — JUnit e Fake | 37/37 |
| Testes de integração — JUnit e MySQL | 10/10 |
| **Total automatizado** | **47/47** |

A suíte também conta com 15 cenários funcionais manuais realizados pelo menu. Os testes de integração utilizam um banco e um usuário exclusivos, com limpeza automática dos registros.

Resultado automatizado registrado antes da última alteração nas validações de tamanho; nova execução pendente. Consulte [os testes](docs/testes.md) para configuração e comandos.

## Documentação

[Banco de dados](docs/banco-de-dados.md)
[Requisitos](docs/requisitos.md) · [Regras de negócio](docs/regras-de-negocio.md) · [Testes](docs/testes.md) · [Diagramas UML](docs/uml/) · [Changelog](CHANGELOG.md)

## Roadmap

| Versão | Objetivo | Situação |
|---|---|---|
| 1.0.0 | Sistema Java em terminal | Concluída |
| 1.1.0 | Qualidade de código e JUnit | Concluída |
| 1.2.0 | MySQL, JDBC e persistência | Em finalização |
| 2.0.0 | Maven, Spring Boot e API REST | Planejada |
| 3.0.0 | Interface web | Planejada |
| 3.1.0 | Autenticação e permissões | Planejada |
| 4.0.0 | CI, Docker e hospedagem | Planejada |

## Autor

**Bruno S. Shrerdes** — Estudante de Análise e Desenvolvimento de Sistemas.

[GitHub](https://github.com/brunoshrerdes)
