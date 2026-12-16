# Regras de Negócio

**Projeto:** TechnoBru Help Desk  
**Versão:** 1.2.0 (em desenvolvimento)  
**Autor:** Bruno S. Shrerdes  
**Última atualização:** 16/12/2026

## Regras implementadas

| Código | Regra |
|---|---|
| RN01 | Cada chamado persistido possui um identificador único. |
| RN02 | Todo novo chamado inicia com status ABERTO. |
| RN03 | Título e descrição são obrigatórios. |
| RN04 | O solicitante é obrigatório. |
| RN05 | A prioridade deve ser válida. |
| RN06 | Um chamado já encerrado não pode ser encerrado novamente. |
| RN10 | Chamados encerrados não podem ser reabertos. |
| RN11 | A recorrência de um problema após o encerramento exige um novo chamado. |
| RN15 | As transições de status devem seguir o ciclo de vida definido. Transições inválidas preservam o estado anterior. |
| RN16 | As prioridades permitidas são ALTA, MEDIA e BAIXA. |
| RN17 | Cadastros rejeitados pelas validações da aplicação não devem ser persistidos. |
| RN18 | Os IDs persistidos são inteiros positivos gerados pelo MySQL (AUTO_INCREMENT), sem garantia de sequência contínua. |
| RN19 | Somente chamados RESOLVIDOS podem ser encerrados. |
| RN20 | Campos de texto obrigatórios não podem ser nulos, vazios ou compostos apenas por espaços. |
| RN21 | Prioridade e status não podem ser nulos. |
| RN22 | Consultas por ID, alterações de status e encerramentos exigem chamados existentes. |
| RN23 | O título pode conter até 150 caracteres Unicode, o solicitante até 100 e a descrição até 65.535 bytes em UTF-8. |

## Prioridades

| Prioridade | Descrição |
|---|---|
| ALTA | Problemas críticos ou de impacto significativo. |
| MEDIA | Problemas que afetam parcialmente as atividades. |
| BAIXA | Solicitações ou problemas de menor impacto. |

A prioridade é definida no cadastro. Não há ordenação automática por prioridade nesta versão.

## Ciclo de vida

```mermaid
flowchart LR
    A[ABERTO] --> B[EM_ATENDIMENTO] --> C[RESOLVIDO] --> D[ENCERRADO]
```

Não é permitido pular etapas, retornar a estados anteriores ou reabrir chamados encerrados.

## Regras planejadas

- O solicitante poderá consultar apenas seus próprios chamados e encerrá-los após a resolução.
- Técnicos e administradores poderão alterar o status dos chamados e encerrá-los após a resolução.
- Técnicos poderão cadastrar apenas usuários do perfil solicitante.
- Administradores poderão gerenciar usuários e permissões.

Essas regras de acesso dependem da implementação futura de autenticação e autorização.

> As validações de tamanho da RN23 foram implementadas, mas ainda aguardam a execução final dos testes. Os identificadores das regras planejadas não foram atribuídos nesta revisão para evitar conflitos com códigos anteriores não disponíveis no trecho original.
