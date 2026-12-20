package br.com.technobru.helpdesk.controller;

import br.com.technobru.helpdesk.dto.ChamadoResponseDTO;
import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.service.GerenciadorChamados;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.sql.SQLException;
import br.com.technobru.helpdesk.dto.CadastrarChamadoDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import br.com.technobru.helpdesk.dto.AlterarStatusDTO;
import org.springframework.web.bind.annotation.PatchMapping;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final GerenciadorChamados gerencia;

    public ChamadoController(GerenciadorChamados gerencia) {
        this.gerencia = gerencia;
    }

    @GetMapping
    public List<ChamadoResponseDTO> listarChamados()
            throws SQLException {

        return gerencia.listarChamados()
                .stream()
                .map(ChamadoResponseDTO::from)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void cadastrarChamado(
            @RequestBody CadastrarChamadoDTO dto)
            throws SQLException {

        gerencia.cadastrarChamado(
                dto.titulo(),
                dto.solicitante(),
                dto.prioridade(),
                dto.descricao());
    }

    @GetMapping("/{id}")
    public ChamadoResponseDTO buscarChamadoPorId(
            @PathVariable("id") int id)
            throws SQLException {

        return ChamadoResponseDTO.from(
                gerencia.buscarChamadoPorId(id));
    }

    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterarStatus(
            @PathVariable("id") int id,
            @RequestBody AlterarStatusDTO dto)
            throws SQLException {

        gerencia.alterarStatusChamado(id, dto.status());
    }

    @PatchMapping("/{id}/encerrar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void encerrarChamado(
            @PathVariable("id") int id)
            throws SQLException {

        gerencia.encerrarChamado(id);
    }
}