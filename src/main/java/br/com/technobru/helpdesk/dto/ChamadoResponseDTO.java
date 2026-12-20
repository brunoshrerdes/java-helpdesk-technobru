package br.com.technobru.helpdesk.dto;

import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;

public record ChamadoResponseDTO(
        int id,
        String titulo,
        String solicitante,
        Prioridade prioridade,
        String descricao,
        Status status) {

    public static ChamadoResponseDTO from(Chamado chamado) {

        return new ChamadoResponseDTO(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getSolicitante(),
                chamado.getPrioridade(),
                chamado.getDescricao(),
                chamado.getStatus());
    }
}