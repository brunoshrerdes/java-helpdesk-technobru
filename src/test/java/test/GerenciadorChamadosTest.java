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
import br.com.technobru.helpdesk.model.Pagina;
import br.com.technobru.helpdesk.model.ResumoChamados;
import br.com.technobru.helpdesk.exception.DadosChamadoInvalidosException;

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
    // TESTES DE PAGINAÇÃO E FILTROS

    @Test
    void deveRejeitarPaginaNegativa() {

        assertThrows(DadosChamadoInvalidosException.class, () -> {

            gerencia.listarChamadosPaginados(
                    -1, 10, null, null, null);
        });
    }

    @Test
    void deveRejeitarTamanhoDePaginaInvalido() {

        assertThrows(DadosChamadoInvalidosException.class, () -> {

            gerencia.listarChamadosPaginados(
                    0, 0, null, null, null);
        });

        assertThrows(DadosChamadoInvalidosException.class, () -> {

            gerencia.listarChamadosPaginados(
                    0, 51, null, null, null);
        });
    }

    @Test
    void devePaginarChamadosEmOrdemDecrescente()
            throws SQLException {

        cadastrarChamadoValido();
        cadastrarChamadoValido();
        cadastrarChamadoValido();

        Pagina<Chamado> primeira = gerencia.listarChamadosPaginados(
                0, 2, null, null, null);

        Pagina<Chamado> segunda = gerencia.listarChamadosPaginados(
                1, 2, null, null, null);

        Pagina<Chamado> foraDoIntervalo = gerencia.listarChamadosPaginados(
                2, 2, null, null, null);

        assertEquals(2, primeira.itens().size());
        assertEquals(3, primeira.itens().get(0).getId());
        assertEquals(2, primeira.itens().get(1).getId());

        assertEquals(3L, primeira.totalElementos());
        assertEquals(2L, primeira.totalPaginas());

        assertEquals(1, segunda.itens().size());
        assertEquals(1, segunda.itens().get(0).getId());

        assertTrue(foraDoIntervalo.itens().isEmpty());
        assertEquals(3L, foraDoIntervalo.totalElementos());
    }

    @Test
    void deveCombinarPesquisaStatusEPrioridade()
            throws SQLException {

        gerencia.cadastrarChamado(
                "Instalação de software",
                "Bruno",
                Prioridade.BAIXA,
                "Instalar programa");

        gerencia.cadastrarChamado(
                "Instalação de sistema",
                "Carlos",
                Prioridade.ALTA,
                "Instalar sistema");

        Pagina<Chamado> resultado = gerencia.listarChamadosPaginados(
                0,
                10,
                "  INSTALACAO  ",
                Status.ABERTO,
                Prioridade.BAIXA);

        assertEquals(1, resultado.itens().size());

        assertEquals(
                "Instalação de software",
                resultado.itens().get(0).getTitulo());

        assertEquals(1L, resultado.totalElementos());
        assertEquals(1L, resultado.totalPaginas());
    }

    @Test
    void deveRetornarPaginaSemResultados()
            throws SQLException {

        cadastrarChamadoValido();

        Pagina<Chamado> resultado = gerencia.listarChamadosPaginados(
                0, 10, "xyz999", null, null);

        assertTrue(resultado.itens().isEmpty());

        assertEquals(0L, resultado.totalElementos());

        assertEquals(0L, resultado.totalPaginas());
    }

    @Test
    void deveObterResumoDosChamados()
            throws SQLException {

        assertEquals(
                new ResumoChamados(0, 0, 0, 0, 0),
                gerencia.obterResumo());

        for (int i = 0; i < 4; i++) {

            cadastrarChamadoValido();
        }

        gerencia.alterarStatusChamado(
                2, Status.EM_ATENDIMENTO);

        gerencia.alterarStatusChamado(
                3, Status.EM_ATENDIMENTO);

        gerencia.alterarStatusChamado(
                3, Status.RESOLVIDO);

        gerencia.alterarStatusChamado(
                4, Status.EM_ATENDIMENTO);

        gerencia.alterarStatusChamado(
                4, Status.RESOLVIDO);

        gerencia.encerrarChamado(4);

        ResumoChamados resumo = gerencia.obterResumo();

        assertEquals(4L, resumo.total());
        assertEquals(1L, resumo.abertos());
        assertEquals(1L, resumo.atendimento());
        assertEquals(1L, resumo.resolvidos());
        assertEquals(1L, resumo.encerrados());
    }
}