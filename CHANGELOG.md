
# Changelog

Todas as alterações relevantes do TechnoBru Help Desk serão documentadas neste arquivo.

O formato é baseado no [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/) e o projeto adota o [Versionamento Semântico](https://semver.org/lang/pt-BR/).

## [Unreleased]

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
