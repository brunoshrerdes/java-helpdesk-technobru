# Regras de Negócio

**Projeto:** TechnoBru Help Desk

**Versão:** 1.1.0

**Autor:** Bruno S. Shrerdes

**Última atualização:** 13/12/2026

## 1. Objetivo

Documentar as regras de negócio do TechnoBru Help Desk, estabelecendo os comportamentos, as validações e as restrições que deverão ser respeitados durante o gerenciamento dos chamados técnicos.

## 2. Regras de negócio implementadas

| Código | Descrição |
|---|---|
| RN01 | Cada chamado deverá possuir um identificador único dentro da execução do sistema. |
| RN02 | Todo novo chamado deverá iniciar com o status ABERTO. |
| RN03 | Todo chamado deverá possuir título e descrição. |
| RN04 | Todo chamado deverá possuir um solicitante. |
| RN05 | Todo chamado deverá possuir uma prioridade válida. |
| RN06 | Não será permitido encerrar um chamado já encerrado. |
| RN10 | Chamados encerrados não poderão ser reabertos. |
| RN11 | Caso um problema volte a ocorrer após o encerramento, deverá ser registrado um novo chamado. |
| RN15 | As alterações de status deverão respeitar o ciclo de vida definido. |
| RN16 | As prioridades permitidas são ALTA, MEDIA e BAIXA. |
| RN17 | Tentativas de cadastro inválido não deverão consumir identificadores. |
| RN18 | Os identificadores deverão ser números inteiros positivos e gerados sequencialmente pelo gerenciador de chamados. |
| RN19 | Somente chamados com status RESOLVIDO poderão ser encerrados. |
| RN20 | Os campos obrigatórios de texto não poderão ser nulos, vazios ou compostos exclusivamente por espaços em branco. |
| RN21 | A prioridade e o status de um chamado não poderão assumir valores nulos. |
| RN22 | Operações de consulta, alteração de status e encerramento deverão ser realizadas sobre chamados existentes. |

## 3. Classificação de prioridades

As prioridades são representadas pelo Enum Prioridade.

| Prioridade | Descrição |
|---|---|
| ALTA | Chamados relacionados a problemas críticos ou com impacto significativo nas atividades. |
| MEDIA | Chamados relacionados a problemas que afetam parcialmente as atividades. |
| BAIXA | Chamados relacionados a solicitações ou problemas de menor impacto operacional. |

A prioridade é informada durante o cadastro do chamado.

A versão atual não realiza ordenação automática dos atend