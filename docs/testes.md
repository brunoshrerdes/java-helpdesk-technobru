# Documentação de Testes

**Projeto:** TechnoBru Help Desk

**Versão:** 1.1.0

**Autor:** Bruno S. Shrerdes

**Data:** 13/12/2026

## 1. Objetivo

Documentar os testes unitários automatizados do TechnoBru Help Desk, validando as principais regras de negócio e operações de gerenciamento dos chamados.

A implementação dos testes tem como objetivos:

- Aumentar a confiabilidade do sistema.
- Validar o comportamento esperado das funcionalidades.
- Identificar possíveis regressões durante a evolução do projeto.
- Facilitar a manutenção do código.
- Preservar as regras de negócio durante a integração de novas tecnologias.

## 2. Tecnologias e ferramentas utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java | Linguagem de desenvolvimento da aplicação e dos testes. |
| JUnit Jupiter API | Implementação dos testes unitários. |
| JUnit Platform Console Standalone 1.14.5 | Execução dos testes automatizados pelo terminal. |
| Visual Studio Code | Ambiente de desenvolvimento. |
| Test Runner for Java | Identificação e execução dos testes pela IDE. |
| PowerShell | Compilação e execução dos testes pelo terminal. |
| Git | Controle de versão. |
| GitHub | Armazenamento e gerenciamento do repositório. |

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

**Sistema operacional:** Windows 11.

**Ambientes de execução:**

- Visual Studio Code — Test Runner for Java.
- PowerShell — JUnit Platform Console Standalone 1.14.5.

### 6.1. Resultados por classe

| Classe | Executados | Aprovados | Falhas |
|---|---:|---:|---:|
| ChamadoTest | 20 | 20 | 0 |
| GerenciadorChamadosTest | 10 | 10 | 0 |
| **Total** | **30** | **30** | **0** |

### 6.2. Resultado da execução conjunta pelo terminal

| Indicador | Resultado |
|---|---:|
| Testes encontrados | 30 |
| Testes iniciados | 30 |
| Testes aprovados | 30 |
| Testes reprovados | 0 |
| Testes ignorados | 0 |
| Testes interrompidos | 0 |
| Contêineres encontrados | 5 |
| Contêineres executados com sucesso | 5 |
| Contêineres com falhas | 0 |
| Tempo de execução registrado | 121 ms |
| Taxa de aprovação | 100% |

Os testes foram executados inicialmente de forma separada pelo Visual Studio Code e posteriormente validados em uma execução conjunta pelo terminal.

Todos os 30 testes automatizados foram aprovados.

O tempo de execução registrado corresponde ao ambiente utilizado e poderá variar conforme o equipamento e a configuração do sistema.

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
├── lib/
│   └── junit-platform-console-standalone-1.14.5.jar
└── test-bin/
    └── Arquivos compilados dos testes
```

### Responsabilidade dos diretórios

| Diretório | Finalidade |
|---|---|
| src/ | Código-fonte da aplicação. |
| test/ | Código-fonte dos testes automatizados. |
| lib/ | Dependências externas utilizadas localmente. |
| test-bin/ | Arquivos compilados para execução dos testes. |

As pastas `lib/` e `test-bin/` não são versionadas no GitHub, conforme a configuração do arquivo `.gitignore`.

As duas classes de teste estão versionadas no repositório.

## 8. Configuração do ambiente de testes

### 8.1. Pré-requisitos

- JDK compatível com o projeto e a versão do JUnit utilizada.
- Git.
- JUnit Platform Console Standalone 1.14.5.
- Visual Studio Code com Extension Pack for Java e Test Runner for Java, caso os testes sejam executados pela IDE.

### 8.2. Obtenção do projeto

```bash
git clone https://github.com/brunoshrerdes/java-helpdesk-technobru.git
```

Acessar o diretório principal:

```bash
cd java-helpdesk-technobru
```

Para reproduzir especificamente os testes da versão 1.1.0 após sua publicação, utilizar a tag correspondente:

```bash
git checkout v1.1.0
```

### 8.3. Configuração da dependência

A biblioteca JUnit não é armazenada no repositório, portanto deverá ser obtida separadamente.

1. Criar a pasta `lib/` no diretório principal do projeto, caso ela não exista.
2. Localizar a dependência `org.junit.platform:junit-platform-console-standalone:1.14.5` no Maven Central.
3. Obter o arquivo `junit-platform-console-standalone-1.14.5.jar`.
4. Armazenar o arquivo na pasta `lib/`.

Repositório de dependências: [Maven Central](https://central.sonatype.com/).

A estrutura esperada é:

```text
lib/
└── junit-platform-console-standalone-1.14.5.jar
```

O gerenciamento das dependências é realizado manualmente nesta versão. A utilização do Maven está planejada para versões futuras.

## 9. Execução dos testes

### 9.1. Execução pelo Visual Studio Code

1. Abrir o diretório principal do projeto no Visual Studio Code.
2. Instalar o Extension Pack for Java.
3. Habilitar o suporte aos testes utilizando o Test Runner for Java.
4. Verificar se a biblioteca JUnit está reconhecida nas dependências do projeto.
5. Acessar o painel de testes (Testing).
6. Localizar as classes ChamadoTest e GerenciadorChamadosTest.
7. Executar todos os testes disponíveis ou cada classe individualmente.
8. Verificar os resultados apresentados pelo Test Runner for Java.

Também é possível utilizar a paleta de comandos, pressionando Ctrl + Shift + P e pesquisando pelo comando Test: Run All Tests.

### 9.2. Execução pelo terminal (PowerShell)

A execução pelo terminal permite validar os testes sem depender da interface gráfica do Visual Studio Code.

Todos os comandos deverão ser executados a partir do diretório principal do projeto.

#### Compilação da aplicação e dos testes

```powershell
javac -encoding UTF-8 -cp "lib/*" -d test-bin -sourcepath src src/Main.java test/ChamadoTest.java test/GerenciadorChamadosTest.java
```

O comando realiza a compilação do código-fonte da aplicação e das classes de teste, utilizando a biblioteca JUnit disponível na pasta `lib/`.

Os arquivos compilados são armazenados na pasta `test-bin/`.

#### Execução dos testes automatizados

```powershell
java -jar "lib/junit-platform-console-standalone-1.14.5.jar" execute --class-path test-bin --scan-class-path
```

O JUnit realiza a identificação e a execução das classes de teste compiladas.

#### Resultado registrado

```text
Test run finished after 121 ms
[         5 containers found      ]
[         0 containers skipped    ]
[         5 containers started    ]
[         0 containers aborted    ]
[         5 containers successful ]
[         0 containers failed     ]
[        30 tests found           ]
[         0 tests skipped         ]
[        30 tests started         ]
[         0 tests aborted         ]
[        30 tests successful      ]
[         0 tests failed          ]
```

A compilação e a execução conjunta dos 30 testes foram validadas com sucesso em 13/12/2026 no ambiente local de desenvolvimento.

## 10. Limitações dos testes atuais

- Os testes automatizados concentram-se nas classes de modelo e serviço.
- A interação com o terminal é validada manualmente.
- Não existem testes de integração com banco de dados.
- Não existem testes de integração com API REST.
- Não existem testes automatizados de interface web.
- Não foi realizada medição de cobertura de código.
- Não existe execução automatizada por meio de pipelines de integração contínua.
- As dependências externas são configuradas manualmente.
- A reprodução dos testes em uma clonagem limpa do repositório ainda não foi validada.

A aprovação de todos os testes demonstra que os comportamentos avaliados estão funcionando conforme o esperado, mas não garante a ausência de defeitos em cenários não testados.

A taxa de aprovação de 100% não representa uma cobertura de código de 100%.

## 11. Evolução dos testes

Nas próximas versões, está prevista a implementação de:

- Testes de integração com MySQL.
- Testes da camada de persistência.
- Gerenciamento automatizado das dependências com Maven.
- Testes de integração com Spring Boot.
- Testes de endpoints da API REST.
- Testes de autenticação e autorização.
- Testes de interface web.
- Medição de cobertura de código.
- Execução automatizada dos testes por meio de integração contínua (CI).

## 12. Conclusão

A implementação dos testes unitários representa um avanço na qualidade do TechnoBru Help Desk.

Os 30 testes aprovados estabelecem uma base de validação das principais regras de negócio, permitindo que o sistema evolua para uma arquitetura com banco de dados, backend e frontend com maior segurança e confiabilidade.

A execução bem-sucedida pelo Visual Studio Code e pelo terminal demonstra que os testes podem ser executados de diferentes formas no ambiente de desenvolvimento utilizado.

Os cenários documentados servirão como referência para a validação de futuras alterações e para a identificação de possíveis regressões durante a evolução do projeto.

---

**TechnoBru Help Desk — v1.1.0**

**Resultado final: 30 testes executados, 30 aprovados e nenhuma falha.**