# Banco de Dados — TechnoBru Help Desk

**Versão:** 1.2.0  
**SGBD:** MySQL 8.0 ou superior  
**Integração:** Java, JDBC e MySQL Connector/J

## 1. Estrutura

O banco `technobru_helpdesk` armazena os chamados técnicos. Seu esquema está definido em [database/schema.sql](../database/schema.sql).

A tabela `chamados` utiliza a codificação `utf8mb4` e herda a collation `utf8mb4_0900_ai_ci` do banco em instalações novas.

| Campo | Tipo | Restrições |
|---|---|---|
| id | INT | Chave primária, AUTO_INCREMENT |
| titulo | VARCHAR(150) | NOT NULL |
| descricao | TEXT | NOT NULL |
| solicitante | VARCHAR(100) | NOT NULL |
| prioridade | ENUM | NOT NULL; ALTA, MEDIA, BAIXA |
| status | ENUM | NOT NULL; ABERTO, EM_ATENDIMENTO, RESOLVIDO, ENCERRADO; padrão ABERTO |

O MySQL gera os identificadores automaticamente. A aplicação valida os campos obrigatórios e seus limites, além das transições de status. A descrição é limitada a 65.535 bytes em UTF-8.

## 2. Configuração

1. Executar `database/schema.sql` no MySQL Workbench com um usuário autorizado a criar bancos e tabelas.
2. Configurar o usuário local `technobru_app` com permissões SELECT, INSERT e UPDATE sobre `technobru_helpdesk.chamados`.
3. Disponibilizar o MySQL Connector/J na pasta `lib/`.
4. Configurar as variáveis de ambiente:

| Variável | Valor |
|---|---|
| DB_URL | jdbc:mysql://localhost:3306/technobru_helpdesk |
| DB_USER | technobru_app |
| DB_PASSWORD | Senha do usuário, definida localmente |

As credenciais não devem ser incluídas no código-fonte ou no GitHub. A classe `ConexaoBanco` centraliza a conexão JDBC, e `ChamadoDAO` executa as operações SQL utilizando PreparedStatement.

## 3. Banco de testes

Os testes de integração utilizam o banco isolado `technobru_helpdesk_test` e o usuário `technobru_test`, com permissões SELECT, INSERT, UPDATE e DELETE na tabela de testes.

A estrutura da tabela deve ser equivalente à da aplicação. Para criá-la, utilizar uma cópia do script com o nome do banco alterado para `technobru_helpdesk_test` tanto no CREATE DATABASE quanto no USE.

**Atenção:** os testes removem registros do banco de testes. Nunca executá-los no banco da aplicação.

As instruções de execução estão em [testes.md](testes.md).

## 4. Evolução

A versão 1.2.0 utiliza somente a tabela `chamados`. Cadastro de usuários, autenticação, permissões e relacionamentos entre tabelas serão implementados em versões futuras.
