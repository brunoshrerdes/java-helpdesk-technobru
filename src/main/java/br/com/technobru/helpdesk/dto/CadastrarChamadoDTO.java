package br.com.technobru.helpdesk.dto;
import br.com.technobru.helpdesk.model.Prioridade;

public record CadastrarChamadoDTO(
    String titulo,
    String solicitante,
    Prioridade prioridade,
    String descricao
) {
}