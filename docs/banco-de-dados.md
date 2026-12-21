# Banco de Dados — TechnoBru Help Desk

**Versão:** 2.0.0-SNAPSHOT  
**SGBD:** MySQL  
**Integração:** Java, JDBC, MySQL Connector/J e Spring Boot  
**Última atualização:** 21/12/2026

## 1. Estrutura

O banco `technobru_helpdesk` armazena os chamados técnicos.

Seu esquema está definido em
[database/schema.sql](../database/schema.sql).

A tabela `chamados` utiliza a codificação `utf8mb4`
e herda a collation `utf8mb4_0900_ai_ci`
do banco em instalações novas.

| Campo | Tipo | Restrições |
|---|---|---|
| id | INT | Chave primária, AUTO_INCREMENT |
| titulo | VARCHAR(150) | NOT NULL |
| descricao | TEXT | NOT NULL |
| solicitante | VARCHAR(100) | NOT NULL |
| prioridade | ENUM | NOT NULL; ALTA, MEDIA, BAIXA |
| status | ENUM | NOT NULL; ABERTO, EM_ATENDIMENTO, RESOLVIDO, ENCERRADO; padrão ABERTO |

O MySQL gera os identificadores automaticamente.
A aplicação valida os campos obrigatórios, seus limites
e as transições de status.

A descrição é limitada a 65.535 bytes em UTF-8.

## 2. Arquitetura de persistência

```mermaid
flowchart TD
    F[Frontend] -->|HTTP| C[ChamadoController]
    C --> S[GerenciadorChamados]
    S --> D[ChamadoDAO]
    D --> CB[ConexaoBanco]
    CB --> DB[(MySQL)]
```

O frontend não possui acesso direto ao banco de dados.

A classe ConexaoBanco centraliza a conexão JDBC.
A classe ChamadoDAO executa as operações SQL utilizando
PreparedStatement e try-with-resources.

As dependências do projeto, incluindo o MySQL Connector/J,
são gerenciadas pelo Maven.

## 3. Configuração do banco da aplicação

1. Executar `database/schema.sql` no MySQL Workbench
   utilizando um usuário autorizado.
2. Criar um usuário específico para a aplicação.
3. Conceder somente as permissões necessárias.

```sql
CREATE USER 'technobru_app'@'localhost'
IDENTIFIED BY 'SUA_SENHA';

GRANT SELECT, INSERT, UPDATE
ON technobru_helpdesk.chamados
TO 'technobru_app'@'localhost';
```

A senha apresentada é apenas um exemplo.
Caso o usuário já exista, não é necessário criá-lo novamente.

## 4. Variáveis de ambiente

| Variável | Valor |
|---|---|
| DB_URL | jdbc:mysql://localhost:3306/technobru_helpdesk |
| DB_USER | technobru_app |
| DB_PASSWORD | Senha definida localmente |

Configuração no PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/technobru_helpdesk"
$env:DB_USER = "technobru_app"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Senha do MySQL" -AsSecureString)).Password
```

Inicialização da aplicação:

```powershell
mvn spring-boot:run
```

As credenciais não devem ser incluídas no código-fonte,
no application.properties ou no GitHub.

## 5. Banco de testes

Os testes de integração utilizam um ambiente isolado.

| Configuração | Valor |
|---|---|
| Banco | technobru_helpdesk_test |
| Usuário | technobru_test |
| Host | localhost |
| Porta | 3306 |
| Permissões | SELECT, INSERT, UPDATE e DELETE na tabela de testes |

A estrutura da tabela deve ser equivalente à utilizada
pela aplicação.

Para criá-la, utilizar uma cópia do script schema.sql
com o nome do banco alterado para technobru_helpdesk_test
tanto no CREATE DATABASE quanto no USE.

O usuário de testes deve possuir permissões somente
no ambiente destinado aos testes.

**Atenção:** os testes de integração removem registros
antes e após cada cenário.

Nunca utilizar o banco da aplicação nem armazenar dados
importantes no banco de testes.

Consulte [testes.md](testes.md) para os comandos de execução.

## 6. Evolução do banco de dados

Atualmente, o sistema utiliza somente a tabela chamados.

Estão previstas as seguintes evoluções:

- Cadastro de usuários.
- Relacionamento entre usuários e chamados.
- Autenticação.
- Controle de permissões.
- Histórico de atendimento.
- Registro de datas e horários dos chamados.

Essas funcionalidades ainda não fazem parte
do esquema atual do banco de dados.