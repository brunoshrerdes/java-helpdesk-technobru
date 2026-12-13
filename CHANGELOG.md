# Changelog

Todas as alterações relevantes do TechnoBru Help Desk serão documentadas neste arquivo.

O formato é baseado no [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/) e o projeto adota o [Versionamento Semântico](https://semver.org/lang/pt-BR/).

## [Unreleased]

## [1.1.0] - 2026-12-13

Melhorias estruturais e implementação de testes automatizados, preparando o sistema para a futura integração com banco de dados e desenvolvimento de uma aplicação web.

### Adicionado

- Enum Prioridade para representação das prioridades ALTA, MEDIA e BAIXA.
- Enum Status para representação dos estados do ciclo de vida dos chamados.
- Método auxiliar lerInteiro() para leitura e validação de entradas numéricas.
- Método auxiliar converterPrioridade() para conversão de entradas em tipos enumerados.
- Métodos específicos para execução das funcionalidades do menu principal.
- Configuração do ambiente de testes utilizando JUnit.
- Classe ChamadoTest com 20 testes unitários automatizados.
- Classe GerenciadorChamadosTest com 10 testes unitários automatizados.
- Documento testes.md com os cenários, resultados e instruções de execução dos testes.
- Instruções de compilação e execução dos testes automatizados pelo terminal.
- Histórico de revisões no documento de requisitos.
- Planejamento de evolução das próximas versões.

### Alterado

- Substituição das Strings de prioridade e status por Enums.
- Alteração da nomenclatura EM ANDAMENTO para EM ATENDIMENTO.
- Adequação dos atributos, construtores e métodos aos novos tipos enumerados.
- Revisão das regras de transição de status.
- Centralização da leitura e validação de entradas numéricas.
- Simplificação do método main().
- Extração das funcionalidades do menu para métodos específicos.
- Melhoria das mensagens de exceção apresentadas ao usuário.
- Melhoria da apresentação dos status no terminal.
- Atualização do arquivo .gitignore para dependências externas e arquivos compilados dos testes.
- Atualização do levantamento de requisitos.
- Atualização das regras de negócio.
- Atualização do diário de desenvolvimento.
- Atualização do diagrama de classes UML.
- Atualização do diagrama de atividades.
- Atualização do diagrama de estados dos chamados.
- Revisão do diagrama de casos de uso.
- Atualização do README.md para apresentação da versão 1.1.0.

### Corrigido

- Incompatibilidade na declaração dos pacotes das classes de teste durante a configuração do JUnit.
- Ausência do arquivo ChamadoTest.java no repositório, identificada durante a validação final pelo terminal.
- Regularização do versionamento das duas classes de teste no GitHub.

### Homologação

- 20 testes unitários da classe Chamado executados e aprovados.
- 10 testes unitários da classe GerenciadorChamados executados e aprovados.
- Total de 30 testes automatizados aprovados.
- 100% de aprovação nos cenários automatizados executados.
- Validação da criação de chamados e dos atributos obrigatórios.
- Validação das transições de status.
- Validação da geração automática e sequencial de identificadores.
- Validação das operações de cadastro, busca, listagem e encerramento.
- Validação da proteção da estrutura da coleção interna.
- Realização de testes manuais durante as etapas de refatoração.
- Validação da compilação da aplicação e dos testes pelo terminal.
- Execução conjunta dos 30 testes utilizando JUnit Platform Console Standalone 1.14.5.
- Nenhum teste ignorado, interrompido ou reprovado.

#### Resultado consolidado dos testes automatizados

| Classe de teste | Executados | Aprovados | Falhas |
|---|---:|---:|---:|
| ChamadoTest | 20 | 20 | 0 |
| GerenciadorChamadosTest | 10 | 10 | 0 |
| **Total** | **30** | **30** | **0** |

**Data da execução:** 13/12/2026.

**Tempo de execução registrado:** 121 ms.

**Taxa de aprovação:** 100% dos cenários executados.

A aprovação dos testes não representa cobertura integral do código-fonte, uma vez que essa métrica ainda não foi avaliada.

### Limitações conhecidas

- Armazenamento de dados exclusivamente em memória.
- Ausência de persistência em banco de dados.
- Interface disponível somente pelo terminal.
- Ausência de autenticação e controle de acesso.
- Gerenciamento manual das dependências externas.
- Ausência de medição de cobertura de código.
- Testes automatizados concentrados nas classes de modelo e serviço.
- Interface do terminal validada manualmente.

### Próximas implementações

- Modelagem do banco de dados.
- Integração com MySQL.
- Persistência de dados utilizando JDBC.
- Implementação da camada de acesso a dados (DAO).
- Testes de integração com banco de dados.

---

## [1.0.0] - 2026-12-12

Primeira versão funcional do TechnoBru Help Desk, desenvolvida em Java puro, com interface interativa pelo terminal e armazenamento de dados em memória.

### Adicionado

- Estrutura inicial do projeto Java.
- Levantamento dos requisitos funcionais e não funcionais.
- Documentação das regras de negócio.
- Diagrama de classes UML.
- Diagrama de casos de uso.
- Diagrama de atividades.
- Diagrama de estados dos chamados.
- Diário de desenvolvimento.
- Classe Chamado para representação dos chamados técnicos.
- Classe GerenciadorChamados para gerenciamento das operações.
- Classe Main para interação com o usuário.
- Menu interativo pelo terminal.
- Cadastro de chamados técnicos.
- Geração automática de identificadores.
- Listagem de chamados.
- Consulta de chamados por ID.
- Alteração de status.
- Encerramento de chamados.
- Controle das transições de status.
- Validação dos atributos dos chamados.
- Validação de entradas numéricas.
- Tratamento de exceções.
- Normalização das entradas de prioridade e status.
- Método auxiliar para exibição dos dados dos chamados.
- Instruções de compilação e execução no README.
- Registro dos 35 testes manuais de homologação.

### Alterado

- Atualização do diagrama de classes conforme a implementação do sistema.
- Centralização da exibição dos chamados em um método reutilizável.
- Melhoria das mensagens apresentadas ao usuário.
- Atualização da documentação técnica.
- Atualização do README para apresentação da primeira versão funcional.
- Organização do roadmap das próximas versões.

### Corrigido

- Problemas de captura de entradas utilizando Scanner.
- Falhas relacionadas ao consumo da quebra de linha.
- Encerramento inesperado diante das entradas inválidas previstas.
- Problemas de validação dos atributos dos chamados.
- Erros relacionados ao escopo de variáveis na listagem.

### Homologação

- 35 testes manuais executados.
- 35 testes aprovados.
- 100% de aprovação nos cenários de homologação previstos.

### Limitações conhecidas

- Armazenamento de dados exclusivamente em memória.
- Ausência de persistência em banco de dados.
- Interface disponível somente pelo terminal.
- Ausência de autenticação e controle de acesso.
- Ausência de testes automatizados.
- Refatoração completa da classe Main planejada para uma versão futura.