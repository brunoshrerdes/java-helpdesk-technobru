package br.com.technobru.helpdesk.controller;

import br.com.technobru.helpdesk.service.GerenciadorChamados;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.ArrayList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;
import br.com.technobru.helpdesk.exception.ChamadoNaoEncontradoException;
import java.util.List;
import java.sql.SQLException;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import br.com.technobru.helpdesk.exception.DadosChamadoInvalidosException;
import static org.mockito.Mockito.verifyNoInteractions;
import br.com.technobru.helpdesk.exception.TransicaoStatusInvalidaException;
import java.sql.SQLException;

@WebMvcTest(ChamadoController.class)
public class ChamadoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GerenciadorChamados gerencia;

    @Test
    public void deveListarChamadosComSucesso() throws Exception {

        when(gerencia.listarChamados()).thenReturn(new ArrayList<>());
        mockMvc.perform(get("/chamados")).andExpect(status().isOk()).andExpect(content().json("[]"));
    }

    @Test
    public void deveListarChamadosCadastrados() throws Exception {

        Chamado chamado = new Chamado(
                43,
                "Computador nao liga",
                "Bruno",
                Prioridade.ALTA,
                "Computador sem sinal de energia",
                Status.ABERTO);

        when(gerencia.listarChamados()).thenReturn(new ArrayList<>(List.of(chamado)));

        mockMvc.perform(get("/chamados")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(43))
                .andExpect(jsonPath("$[0].status").value("ABERTO"));
    }

    @Test
    public void deveBuscarChamadoPorId() throws Exception {

        Chamado chamado = new Chamado(
                43,
                "Computador nao liga",
                "Bruno",
                Prioridade.ALTA,
                "Computador sem sinal de energia",
                Status.ABERTO);

        when(gerencia.buscarChamadoPorId(43)).thenReturn(chamado);

        mockMvc.perform(get("/chamados/43")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(43))
                .andExpect(jsonPath("$.titulo").value("Computador nao liga"))
                .andExpect(jsonPath("$.status").value("ABERTO"));

        verify(gerencia).buscarChamadoPorId(43);
    }

    @Test
    public void deveRetornar404QuandoChamadoNaoExiste() throws Exception {

        when(gerencia.buscarChamadoPorId(99999))
                .thenThrow(new ChamadoNaoEncontradoException(
                        "Chamado não encontrado!"));

        mockMvc.perform(get("/chamados/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").value("Chamado não encontrado"))
                .andExpect(jsonPath("$.detail").value("Chamado não encontrado!"));
    }

    @Test
    public void deveCadastrarChamadoComSucesso() throws Exception {

        String json = """
                {
                    "titulo": "Computador nao liga",
                    "solicitante": "Bruno",
                    "prioridade": "ALTA",
                    "descricao": "Computador sem sinal de energia"
                }
                """;

        mockMvc.perform(post("/chamados")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated());

        verify(gerencia).cadastrarChamado(
                "Computador nao liga",
                "Bruno",
                Prioridade.ALTA,
                "Computador sem sinal de energia");
    }

    @Test
    public void deveAlterarStatusComSucesso() throws Exception {

        String json = """
                {
                    "status": "EM_ATENDIMENTO"
                }
                """;

        mockMvc.perform(patch("/chamados/43/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isNoContent());

        verify(gerencia).alterarStatusChamado(
                43,
                Status.EM_ATENDIMENTO);
    }

    @Test
    public void deveEncerrarChamadoComSucesso() throws Exception {

        mockMvc.perform(patch("/chamados/43/encerrar"))
                .andExpect(status().isNoContent());

        verify(gerencia).encerrarChamado(43);
    }

    @Test
    public void deveRetornar400QuandoDadosInvalidos() throws Exception {

        String json = """
                {
                    "titulo": "",
                    "solicitante": "Bruno",
                    "prioridade": "ALTA",
                    "descricao": "Teste de validacao"
                }
                """;

        doThrow(new DadosChamadoInvalidosException(
                "Não é permitido Título em Branco!"))
                .when(gerencia)
                .cadastrarChamado(
                        "",
                        "Bruno",
                        Prioridade.ALTA,
                        "Teste de validacao");

        mockMvc.perform(post("/chamados")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value("Dados do chamado inválidos"))
                .andExpect(jsonPath("$.detail").value("Não é permitido Título em Branco!"));
    }

    @Test
    public void deveRetornar400QuandoJsonMalformado() throws Exception {

        String json = """
                {
                    "status":
                """;

        mockMvc.perform(patch("/chamados/43/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value("Corpo da requisição inválido"))
                .andExpect(jsonPath("$.detail").value(
                        "Verifique os campos e os valores enviados na requisição."));

        verifyNoInteractions(gerencia);
    }

    @Test
    public void deveRetornar409QuandoTransicaoInvalida() throws Exception {

        String json = """
                {
                    "status": "ABERTO"
                }
                """;

        doThrow(new TransicaoStatusInvalidaException(
                "Transição de status inválida!"))
                .when(gerencia)
                .alterarStatusChamado(43, Status.ABERTO);

        mockMvc.perform(patch("/chamados/43/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.title").value("Transição de status inválida"))
                .andExpect(jsonPath("$.detail").value("Transição de status inválida!"));

        verify(gerencia).alterarStatusChamado(43, Status.ABERTO);
    }

    @Test
    public void deveRetornar500QuandoBancoFalhar() throws Exception {

        when(gerencia.listarChamados())
                .thenThrow(new SQLException("Falha simulada no banco de dados"));

        mockMvc.perform(get("/chamados"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.title").value("Erro interno do servidor"))
                .andExpect(jsonPath("$.detail").value("Não foi possível realizar a operação."));

        verify(gerencia).listarChamados();
    }
}