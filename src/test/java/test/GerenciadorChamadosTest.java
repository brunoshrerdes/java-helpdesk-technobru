package test;

import org.junit.jupiter.api.Test;

import br.com.technobru.helpdesk.service.GerenciadorChamados;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;

import java.sql.SQLException;
import java.util.ArrayList;

public class GerenciadorChamadosTest {

    private GerenciadorChamados gerencia;

    // Executado antes de cada teste
    @BeforeEach
    void prepararTeste() {
        gerencia = new GerenciadorChamados(
                new ChamadoDAOFake());
    }

    // Método auxiliar para cadastrar um chamado válido
    private void cadastrarChamadoValido() throws SQLException {
        gerencia.cadastrarChamado("Problema na impressora", "Bruno", Prioridade.ALTA, "Impressora não funciona");
    }

    // TESTES DE CADASTRO

    @Test
    void deveCadastrarChamado() throws SQLException {
        cadastrarChamadoValido();

        assertEquals(1, gerencia.listarChamados().size());

        Chamado chamado = gerencia.buscarChamadoPorId(1);

        assertEquals("Problema na impressora", chamado.getTitulo());
        assertEquals("Bruno", chamado.getSolicitante());
        assertEquals(Prioridade.ALTA, chamado.getPrioridade());
        assertEquals(Status.ABERTO, chamado.getStatus());
    }

    @Test
    void deveGerarIdsUnicos() throws SQLException {

        cadastrarChamadoValido();
        cadastrarChamadoValido();
        cadastrarChamadoValido();

        ArrayList<Chamado> lista = gerencia.listarChamados();

        assertEquals(3, lista.size());

        assertTrue(lista.get(0).getId() > 0);
        assertTrue(lista.get(1).getId() > 0);
        assertTrue(lista.get(2).getId() > 0);

        assertTrue(lista.get(0).getId() != lista.get(1).getId());
        assertTrue(lista.get(0).getId() != lista.get(2).getId());
        assertTrue(lista.get(1).getId() != lista.get(2).getId());
    }

    @Test
    void deveImpedirPersistenciaDeCadastroInvalido()
            throws SQLException {

        assertThrows(IllegalArgumentException.class, () -> {

            gerencia.cadastrarChamado(
                    "",
                    "Bruno",
                    Prioridade.ALTA,
                    "Descrição");
        });

        assertTrue(gerencia.listarChamados().isEmpty());

        cadastrarChamadoValido();

        assertEquals(1, gerencia.listarChamados().size());

        assertTrue(
                gerencia.listarChamados().get(0).getId() > 0);
    }

    // TESTES DE BUSCA E LISTAGEM

    @Test
    void deveRetornarListaVazia() throws SQLException {
        assertTrue(gerencia.listarChamados().isEmpty());
    }

    @Test
    void deveBuscarChamadoPorId() throws SQLException {
        cadastrarChamadoValido();

        Chamado chamado = gerencia.buscarChamadoPorId(1);

        assertEquals(1, chamado.getId());
        assertEquals("Problema na impressora", chamado.getTitulo());
    }

    @Test
    void deveImpedirBuscaDeIdInexistente() {
        assertThrows(IllegalArgumentException.class, () -> {
            gerencia.buscarChamadoPorId(999);
        });
    }

    @Test
    void deveProtegerListaInterna() throws SQLException {
        cadastrarChamadoValido();

        gerencia.listarChamados().clear();

        assertEquals(1, gerencia.listarChamados().size());
    }

    // TESTES DE ALTERAÇÃO E ENCERRAMENTO

    @Test
    void deveAlterarStatusDoChamado() throws SQLException {
        cadastrarChamadoValido();

        gerencia.alterarStatusChamado(
                1, Status.EM_ATENDIMENTO);

        assertEquals(
                Status.EM_ATENDIMENTO,
                gerencia.buscarChamadoPorId(1).getStatus());
    }

    @Test
    void deveImpedirTransicaoInvalida() throws SQLException {
        cadastrarChamadoValido();

        assertThrows(IllegalArgumentException.class, () -> {
            gerencia.alterarStatusChamado(
                    1, Status.RESOLVIDO);
        });

        assertEquals(
                Status.ABERTO,
                gerencia.buscarChamadoPorId(1).getStatus());
    }

    @Test
    void deveEncerrarChamadoResolvido() throws SQLException {
        cadastrarChamadoValido();

        gerencia.alterarStatusChamado(
                1, Status.EM_ATENDIMENTO);

        gerencia.alterarStatusChamado(
                1, Status.RESOLVIDO);

        gerencia.encerrarChamado(1);

        assertEquals(
                Status.ENCERRADO,
                gerencia.buscarChamadoPorId(1).getStatus());
    }
}