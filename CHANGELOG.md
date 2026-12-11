# Changelog

Todas as alterações relevantes do TechnoBru Help Desk serão documentadas neste arquivo.

## [Unreleased]

### Adicionado

- Definição do escopo inicial do projeto.
- Levantamento dos requisitos funcionais e não funcionais.
- Definição das regras de negócio.
- Modelagem UML preliminar.
- Estrutura inicial de diretórios.
- Configuração do arquivo `.gitignore`.
- Documentação inicial do projeto.
- Classe `Chamado` para representação dos chamados de suporte técnico.
- Encapsulamento dos atributos da classe.
- Construtor, getters e setters.
- Validação dos atributos obrigatórios.
- Validação das prioridades ALTA, MEDIA e BAIXA.
- Controle das transições de status dos chamados.
- Método de encerramento de chamados.
- Tratamento de exceções para operações inválidas.
- Classe `GerenciadorChamados` para gerenciamento dos chamados.
- Armazenamento de múltiplos chamados em memória utilizando ArrayList.
- Geração automática e sequencial de IDs.
- Cadastro e listagem de chamados.
- Busca de chamados por ID.
- Alteração de status e encerramento de chamados pelo gerenciador.
- Proteção da estrutura da coleção original.

### Alterado

- Separação das responsabilidades entre as classes `Chamado`, `GerenciadorChamados` e `Main`.
- Refatoração da listagem de chamados, transferindo a responsabilidade de exibição dos dados para a classe `Main`.
- Atualização do diagrama de classes UML para refletir a implementação atual do sistema.