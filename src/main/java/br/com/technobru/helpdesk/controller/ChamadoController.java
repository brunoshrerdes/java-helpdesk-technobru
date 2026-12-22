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
import br.com.technobru.helpdesk.model.Pagina;
import br.com.technobru.helpdesk.model.ResumoChamados;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;
import org.springframework.web.bind.annotation.RequestParam;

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

    @GetMapping("/paginados")
    public Pagina<ChamadoResponseDTO> listarChamadosPaginados(

            @RequestParam(name = "pagina", defaultValue = "0") int pagina,

            @RequestParam(name = "tamanho", defaultValue = "10") int tamanho,

            @RequestParam(name = "pesquisa", required = false) String pesquisa,

            @RequestParam(name = "status", required = false) Status status,

            @RequestParam(name = "prioridade", required = false) Prioridade prioridade)

            throws SQLException {

        Pagina<Chamado> resultado = gerencia.listarChamadosPaginados(
                pagina,
                tamanho,
                pesquisa,
                status,
                prioridade);

        List<ChamadoResponseDTO> itens = resultado.itens()
                .stream()
                .map(ChamadoResponseDTO::from)
                .toList();

        return new Pagina<>(
                itens,
                resultado.pagina(),
                resultado.tamanho(),
                resultado.totalElementos());
    }

    @GetMapping("/resumo")
    public ResumoChamados obterResumo()
            throws SQLException {

        return gerencia.obterResumo();
    }
}