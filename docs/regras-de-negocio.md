# Regras de Negócio

**Projeto:** TechnoBru Help Desk

## 1. Regras da versão inicial

| Código | Descrição |
|---|---|
| RN01 | Cada chamado deverá possuir um identificador único. |
| RN02 | Todo novo chamado deverá iniciar com o status ABERTO. |
| RN03 | Todo chamado deverá possuir título e descrição. |
| RN04 | Todo chamado deverá possuir um solicitante. |
| RN05 | Todo chamado deverá possuir uma prioridade. |
| RN06 | Não será permitido encerrar um chamado já encerrado. |
| RN10 | Chamados encerrados não poderão ser reabertos. |
| RN11 | Caso um problema volte a ocorrer após o encerramento, deverá ser registrado um novo chamado. |
| RN15 | As alterações de status deverão respeitar o ciclo de vida definido. |

## 2. Ciclo de vida do chamado

| Estado atual | Próximo estado permitido |
|---|---|
| ABERTO | EM ANDAMENTO |
| EM ANDAMENTO | RESOLVIDO |
| RESOLVIDO | ENCERRADO |
| ENCERRADO | Nenhum |

## 3. Regras planejadas para versões futuras

| Código | Descrição |
|---|---|
| RN07 | Solicitantes poderão visualizar somente seus próprios chamados. |
| RN08 | Somente técnicos e administradores poderão alterar o status de atendimento e marcar chamados como resolvidos. |
| RN09 | Solicitantes somente poderão encerrar seus próprios chamados após a resolução. |
| RN12 | Técnicos poderão cadastrar somente solicitantes. |
| RN13 | Administradores poderão cadastrar usuários de qualquer perfil. |
| RN14 | Somente administradores poderão gerenciar permissões. |

## 4. Observações

As regras de negócio serão revisadas e atualizadas conforme a evolução do sistema.