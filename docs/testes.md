# Documentação de Testes

**Projeto:** TechnoBru Help Desk

**Versão:** 1.1.0

**Autor:** Bruno S. Shrerdes

**Data:** 13/12/2026

## 1. Objetivo

Documentar os testes unitários automatizados do TechnoBru Help Desk, garantindo a validação das principais regras de negócio e operações de gerenciamento dos chamados.

A implementação dos testes tem como objetivos:

- Aumentar a confiabilidade do sistema.
- Validar o comportamento esperado das funcionalidades.
- Identificar possíveis regressões durante a evolução do projeto.
- Facilitar a manutenção do código.
- Preservar as regras de negócio durante a integração de novas tecnologias.

## 2. Tecnologias e ferramentas utilizadas

- Java.
- JUnit.
- JUnit Jupiter API.
- Visual Studio Code.
- Test Runner for Java.
- Git e GitHub.

## 3. Estratégia de testes

Os testes automatizados foram organizados em duas classes, separando a validação do modelo de domínio das operações da camada de serviço.

| Classe de teste | Classe testada | Responsabilidade |
|---|---|---|
| ChamadoTest | Chamado | Validar atributos, regras de negócio e transições de status. |
| GerenciadorChamadosTest | GerenciadorChamados | Validar cadastro, busca, listagem, alteração e encerramento de chamados. |

### 3.1. Recursos do JUnit utilizados

| Recurso | Finalidade |
|---|---|
| @Test | Identificar métodos de teste. |
| @BeforeEach | Preparar o ambiente antes de cada teste. |
| assertEquals() | Comparar o resultado esperado com o resultado obtido. |
| assertThrows() | Verificar o lançamento de exceções esperadas. |
| assertTrue() | Verificar se determinada condição é verdadeira. |

Os testes são independentes, evitando que a execução de um cenário interfira nos resultados dos demais.

## 4. Testes da classe Chamado

### 4.1. Criação de chamados

| Código | Cenário | Resultado |
|---|---|---|
| CT01 | Criar chamado com status inicial ABERTO. | Aprovado |
| CT02 | Armazenar corretamente os atributos do chamado. | Aprovado |

### 4.2. Validação de atributos

| Código | Cenário | Resultado |
|---|---|---|
| CT03 | Impedir identificador igual a zero. | Aprovado |
| CT04 | Impedir identificador negativo. | Aprovado |
| CT05 | Impedir título vazio. | Aprovado |
| CT06 | Impedir título nulo. | Aprovado |
| CT07 | Impedir solicitante vazio. | Aprovado |
| CT08 | Impedir solicitante nulo. | Aprovado |
| CT09 | Impedir prioridade nula. | Aprovado |
| CT10 | Impedir descrição vazia. | Aprovado |
| CT11 | Impedir descrição nula. | Aprovado |

### 4.3. Alteração de atributos

| Código | Cenário | Resultado |
|---|---|---|
| CT12 | Alterar a prioridade do chamado. | Aprovado |
| CT13 | Alterar a descrição do chamado. | Aprovado |

### 4.4. Transições de status

| Código | Cenário | Resultado |
|---|---|---|
| CT14 | Permitir o início do atendimento. | Aprovado |
| CT15 | Permitir a resolução do chamado em atendimento. | Aprovado |
| CT16 | Permitir o encerramento de chamado resolvido. | Aprovado |
| CT17 | Impedir a resolução direta de chamado aberto. | Aprovado |
| CT18 | Impedir o encerramento direto de chamado aberto. | Aprovado |
| CT19 | Impedir a reabertura de chamado encerrado. | Aprovado |
| CT20 | Impedir a atribuição de status nulo. | Aprovado |

## 5. Testes da classe GerenciadorChamados

### 5.1. Cadastro e geração de identificadores

| Código | Cenário | Resultado |
|---|---|---|
| GT01 | Cadastrar um chamado corretamente. | Aprovado |
| GT02 | Gerar identificadores sequenciais. | Aprovado |
| GT03 | Preservar o próximo identificador após cadastro inválido. | Aprovado |

### 5.2. Busca e listagem

| Código | Cenário | Resultado |
|---|---|---|
| GT04 | Retornar uma lista vazia quando não existem chamados. | Aprovado |
| GT05 | Buscar um chamado pelo identificador. | Aprovado |
| GT06 | Lançar exceção ao buscar chamado inexistente. | Aprovado |
| GT07 | Proteger a estrutura da lista interna contra alterações externas. | Aprovado |

### 5.3. Alteração e encerramento

| Código | Cenário | Resultado |
|---|---|---|
| GT08 | Alterar corretamente o status de um chamado. | Aprovado |
| GT09 | Impedir uma transição de status inválida. | Aprovado |
| GT10 | Encerrar um chamado resolvido. | Aprovado |

## 6. Resultados consolidados

**Data de execução:** 13/12/2026

**Ambiente:** Visual Studio Code — Test Runner for Java.

| Classe | Executados | Aprovados | Falhas |
|---|---:|---:|---:|
| ChamadoTest | 20 | 20 | 0 |
| GerenciadorChamadosTest | 10 | 10 | 0 |
| **Total** | **30** | **30** | **0** |

**Taxa de aprovação: 100% dos cenários executados.**

Os resultados foram obtidos por meio da execução separada das duas classes de teste.

## 7. Organização dos arquivos

```text
java-helpdesk-technobru/
├── src/
│   ├── model/
│   │   ├── Chamado.java
│   │   ├── Prioridade.java
│   │   └── Status.java
│   ├── service/
│   │   └── GerenciadorChamados.java
│   └── Main.java
├── test/
│   ├── ChamadoTest.java
│   └── GerenciadorChamadosTest.java
└── lib/
    └── Biblioteca JUnit Platform Console Standalone (.jar)
```

A pasta lib contém dependências externas utilizadas localmente e não é versionada no GitHub.

## 8. Configuração do ambiente de testes

### Pré-requisitos

- JDK compatível com o projeto e a versão instalada do JUnit.
- Visual Studio Code.
- Extension Pack for Java.
- Test Runner for Java.

### Configuração

1. Clonar o repositório do projeto.
2. Abrir o diretório principal no Visual Studio Code.
3. Habilitar o suporte aos testes Java com JUnit.
4. Adicionar a biblioteca JUnit Platform Console Standalone à pasta lib.
5. Verificar se a biblioteca está reconhecida nas dependências do projeto Java.
6. Confirmar que as classes de teste foram identificadas pelo Test Runner for Java.

## 9. Execução dos testes

1. Abrir o projeto no Visual Studio Code.
2. Acessar o painel de testes (Testing).
3. Localizar as classes ChamadoTest e GerenciadorChamadosTest.
4. Executar todos os testes disponíveis ou executar cada classe individualmente.
5. Verificar os resultados apresentados pelo Test Runner for Java.

Também é possível utilizar a paleta de comandos, pressionando Ctrl + Shift + P e pesquisando pelo comando Test: Run All Tests.

## 10. Limitações dos testes atuais

- Os testes automatizados concentram-se nas classes de modelo e serviço.
- A interação com o terminal é validada manualmente.
- Não existem testes de integração com banco de dados.
- Não existem testes de integração com API REST.
- Não existem testes automatizados de interface web.
- Não foi realizada medição de cobertura de código.

A aprovação de todos os testes demonstra que os comportamentos avaliados estão funcionando conforme o esperado, mas não garante a ausência de defeitos em cenários não testados.

## 11. Evolução dos testes

Nas próximas versões, está prevista a implementação de:

- Testes de integração com MySQL.
- Testes da camada de persistência.
- Testes de integração com Spring Boot.
- Testes de endpoints da API REST.
- Testes de autenticação e autorização.
- Testes de interface web.
- Medição de cobertura de código.
- Execução automatizada dos testes por meio de integração contínua (CI).

## 12. Conclusão

A implementação dos testes unitários representa um avanço na qualidade do TechnoBru Help Desk.

Os 30 testes aprovados estabelecem uma base de validação das principais regras de negócio, permitindo que o sistema evolua para uma arquitetura com banco de dados, backend e frontend com maior segurança e confiabilidade.