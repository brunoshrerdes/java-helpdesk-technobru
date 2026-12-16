# Documentação de Testes

**Projeto:** TechnoBru Help Desk  
**Versão:** 1.2.0  
**Autor:** Bruno S. Shrerdes  
**Última atualização:** 16/12/2026

## 1. Estratégia de testes

O projeto utiliza JUnit para validar as regras de negócio, as operações de gerenciamento e a persistência de chamados no MySQL.

| Classe | Tipo | Responsabilidade |
|---|---|---|
| ChamadoTest | Unitário | Validação de atributos, criação e reconstrução de chamados, prioridades e transições de status. |
| GerenciadorChamadosTest | Unitário | Cadastro, busca, listagem, alteração e encerramento, utilizando ChamadoDAOFake. |
| GerenciadorChamadosIntegracaoTest | Integração | Validação das operações com o MySQL real por meio de JDBC. |

O ChamadoDAOFake simula a persistência em memória, permitindo executar os testes unitários sem conexão com o banco de dados.

## 2. Resultados registrados

| Versão | Tipo | Executados | Aprovados | Falhas |
|---|---|---:|---:|---:|
| 1.0.0 | Manuais | 35 | 35 | 0 |
| 1.1.0 | Unitários | 30 | 30 | 0 |
| 1.2.0 | Unitários | 37 | 37 | 0 |
| 1.2.0 | Integração | 10 | 10 | 0 |

A execução final dos testes de regressão foi realizada em
16/12/2026, após as alterações na classe Chamado.

Os 47 testes automatizados foram aprovados, sendo 27 do modelo, 10 do serviço e 10 de integração com MySQL, sem falhas, 
interrupções ou testes ignorados.

**Taxa de aprovação:** 100% dos cenários executados.

## 3. Pré-requisitos

- JDK compatível com o projeto e as bibliotecas.
- JUnit Platform Console Standalone 1.14.5 na pasta `lib/`.
- MySQL Server em execução para os testes de integração e arquivo JAR do MySQL Connector/J na pasta `lib/`.

As bibliotecas externas e os arquivos compilados não são versionados. As dependências podem ser obtidas no [Maven Central](https://central.sonatype.com/).

## 4. Executar testes unitários

No PowerShell, a partir da raiz do projeto:

```powershell
javac -encoding UTF-8 -cp "lib/*" -d test-bin -sourcepath src test/ChamadoTest.java test/ChamadoDAOFake.java test/GerenciadorChamadosTest.java
java -cp "test-bin;lib/*" org.junit.platform.console.ConsoleLauncher execute --select-class test.ChamadoTest --select-class test.GerenciadorChamadosTest
```

## 5. Executar testes de integração

Preparar no MySQL o banco exclusivo `technobru_helpdesk_test`, com a tabela `chamados` compatível com o esquema da aplicação. O usuário `technobru_test` deve possuir acesso local e permissões SELECT, INSERT, UPDATE e DELETE somente sobre a tabela de testes.

**Atenção:** os testes excluem os registros da tabela de testes antes e após cada cenário. Nunca utilizar o banco da aplicação nem armazenar dados importantes no banco de testes.

A classe de integração verifica as variáveis de ambiente, o banco selecionado e a identidade da conexão antes de limpar a tabela.

Configurar as variáveis no PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/technobru_helpdesk_test"
$env:DB_USER = "technobru_test"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Senha do MySQL de testes" -AsSecureString)).Password
```

Compilar e executar a suíte completa (unitários e integração):

```powershell
javac -encoding UTF-8 -cp "lib/*" -d test-bin -sourcepath src test/ChamadoTest.java test/ChamadoDAOFake.java test/GerenciadorChamadosTest.java test/GerenciadorChamadosIntegracaoTest.java
java -cp "test-bin;lib/*" org.junit.platform.console.ConsoleLauncher execute --select-class test.ChamadoTest --select-class test.GerenciadorChamadosTest --select-class test.GerenciadorChamadosIntegracaoTest
```

Ao finalizar, remover as credenciais de teste da sessão:

```powershell
Remove-Item Env:DB_URL, Env:DB_USER, Env:DB_PASSWORD
```

## 6. Limitações e evolução

- A interface de terminal é validada manualmente.
- Ainda não há medição de cobertura de código ou pipeline de integração contínua (CI).
- Testes de API REST, autenticação e interface web serão implementados nas próximas versões.
- Os limites de tamanho dos campos ainda não possuem testes automatizados específicos.

A aprovação de todos os cenários executados não equivale a 100% de cobertura de código.
