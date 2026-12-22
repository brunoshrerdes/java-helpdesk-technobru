package test;

import org.junit.jupiter.api.Test;
import br.com.technobru.helpdesk.config.ConexaoBanco;
import br.com.technobru.helpdesk.service.GerenciadorChamados;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertThrows;
import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;
import br.com.technobru.helpdesk.exception.ChamadoNaoEncontradoException;
import br.com.technobru.helpdesk.exception.DadosChamadoInvalidosException;
import br.com.technobru.helpdesk.exception.TransicaoStatusInvalidaException;
import java.util.ArrayList;
import br.com.technobru.helpdesk.model.Pagina;
import br.com.technobru.helpdesk.model.ResumoChamados;

public class GerenciadorChamadosIntegracaoTest {
    private GerenciadorChamados gerencia;

    private int cadastrarChamadoValido() throws SQLException {

        gerencia.cadastrarChamado(
                "Computador lento",
                "Bruno",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão");

        return gerencia.listarChamados().get(0).getId();
    }

    @Test
    void deveImpedirBuscaDeChamadoInexistenteNoBanco()
            throws SQLException {

        assertTrue(gerencia.listarChamados().isEmpty());

        assertThrows(ChamadoNaoEncontradoException.class, () -> {

            gerencia.buscarChamadoPorId(999);

        });
    }

    @Test
    void devePersistirAlteracaoDeStatusNoBanco()
            throws SQLException {

        int id = cadastrarChamadoValido();

        gerencia.alterarStatusChamado(
                id, Status.EM_ATENDIMENTO);

        Chamado atualizado = gerencia.buscarChamadoPorId(id);

        assertEquals(Status.EM_ATENDIMENTO, atualizado.getStatus());
    }

    @Test
    void deveImpedirPersistenciaDeCadastroInvalido()
            throws SQLException {

        assertThrows(DadosChamadoInvalidosException.class, () -> {

            gerencia.cadastrarChamado(
                    "",
                    "Bruno",
                    Prioridade.ALTA,
                    "Descrição do problema");

        });

        assertTrue(gerencia.listarChamados().isEmpty());
    }

    @Test
    void deveImpedirTransicaoInvalidaNoBanco()
            throws SQLException {

        int id = cadastrarChamadoValido();

        assertThrows(TransicaoStatusInvalidaException.class, () -> {

            gerencia.alterarStatusChamado(
                    id, Status.RESOLVIDO);

        });

        Chamado chamado = gerencia.buscarChamadoPorId(id);

        assertEquals(
                Status.ABERTO,
                chamado.getStatus());
    }

    @Test
    void deveEncerrarChamadoResolvidoNoBanco()
            throws SQLException {

        int id = cadastrarChamadoValido();

        gerencia.alterarStatusChamado(
                id, Status.EM_ATENDIMENTO);

        gerencia.alterarStatusChamado(
                id, Status.RESOLVIDO);

        gerencia.encerrarChamado(id);

        Chamado encerrado = gerencia.buscarChamadoPorId(id);

        assertEquals(
                Status.ENCERRADO,
                encerrado.getStatus());
    }

    @BeforeAll
    static void verificarAmbiente() throws SQLException {

        String urlEsperada = "jdbc:mysql://localhost:3306/technobru_helpdesk_test";

        if (!urlEsperada.equals(System.getenv("DB_URL")) ||
                !"technobru_test".equals(System.getenv("DB_USER"))) {

            throw new IllegalStateException(
                    "A execução exige o banco e o usuário de testes!");
        }

        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(
                        "SELECT DATABASE(), CURRENT_USER()");
                ResultSet rs = stmt.executeQuery()) {

            assertTrue(rs.next());

            assertEquals(
                    "technobru_helpdesk_test",
                    rs.getString(1));

            assertEquals(
                    "technobru_test@localhost",
                    rs.getString(2));
        }
    }

    private void limparBanco() throws SQLException {

        verificarAmbiente();

        String sql = "DELETE FROM technobru_helpdesk_test.chamados";

        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.executeUpdate();
        }
    }

    @BeforeEach
    void prepararTeste() throws SQLException {

        limparBanco();

        gerencia = new GerenciadorChamados();
    }

    @AfterEach
    void finalizarTeste() throws SQLException {

        limparBanco();
    }

    @Test
    void deveConectarAoBancoDeTestes() throws SQLException {

        try (Connection conexao = ConexaoBanco.conectar()) {

            assertTrue(conexao.isValid(5));

            assertEquals(
                    "technobru_helpdesk_test",
                    conexao.getCatalog());
        }
    }

    @Test
    void deveCadastrarChamadoNoBanco() throws SQLException {

        gerencia.cadastrarChamado(
                "Computador lento",
                "Bruno",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão");

        ArrayList<Chamado> lista = gerencia.listarChamados();

        assertEquals(1, lista.size());

        Chamado chamado = lista.get(0);

        assertTrue(chamado.getId() > 0);
        assertEquals("Computador lento", chamado.getTitulo());
        assertEquals("Bruno", chamado.getSolicitante());
        assertEquals(Prioridade.MEDIA, chamado.getPrioridade());
        assertEquals("Sistema apresenta lentidão", chamado.getDescricao());
        assertEquals(Status.ABERTO, chamado.getStatus());
    }

    @Test
    void deveListarChamadosPersistidos() throws SQLException {

        gerencia.cadastrarChamado(
                "Problema na impressora",
                "Carlos",
                Prioridade.ALTA,
                "Impressora não funciona");

        gerencia.cadastrarChamado(
                "Computador lento",
                "Maria",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão");

        assertEquals(2, gerencia.listarChamados().size());
    }

    @Test
    void deveGerarIdsUnicosNoBanco() throws SQLException {

        gerencia.cadastrarChamado(
                "Problema na impressora",
                "Carlos",
                Prioridade.ALTA,
                "Impressora não funciona");

        gerencia.cadastrarChamado(
                "Computador lento",
                "Maria",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão");

        ArrayList<Chamado> lista = gerencia.listarChamados();

        assertEquals(2, lista.size());

        int primeiroId = lista.get(0).getId();
        int segundoId = lista.get(1).getId();

        assertTrue(primeiroId > 0);
        assertTrue(segundoId > 0);
        assertTrue(primeiroId != segundoId);
    }

    @Test
    void deveBuscarChamadoPorIdNoBanco() throws SQLException {

        gerencia.cadastrarChamado(
                "Computador lento",
                "Bruno",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão");

        int id = gerencia.listarChamados().get(0).getId();

        Chamado encontrado = gerencia.buscarChamadoPorId(id);

        assertEquals(id, encontrado.getId());
        assertEquals("Computador lento", encontrado.getTitulo());
        assertEquals("Bruno", encontrado.getSolicitante());
        assertEquals(Status.ABERTO, encontrado.getStatus());
    }
    // TESTES DE PAGINAÇÃO E FILTROS NO MYSQL

    @Test
    void devePaginarChamadosNoBancoEmOrdemDecrescente()
            throws SQLException {

        gerencia.cadastrarChamado(
                "Primeiro chamado", "Bruno",
                Prioridade.ALTA, "Descrição");

        gerencia.cadastrarChamado(
                "Segundo chamado", "Carlos",
                Prioridade.MEDIA, "Descrição");

        gerencia.cadastrarChamado(
                "Terceiro chamado", "Maria",
                Prioridade.BAIXA, "Descrição");

        Pagina<Chamado> primeira = gerencia.listarChamadosPaginados(
                0, 2, null, null, null);

        Pagina<Chamado> segunda = gerencia.listarChamadosPaginados(
                1, 2, null, null, null);

        Pagina<Chamado> foraDoIntervalo = gerencia.listarChamadosPaginados(
                2, 2, null, null, null);

        assertEquals(2, primeira.itens().size());

        assertEquals(
                "Terceiro chamado",
                primeira.itens().get(0).getTitulo());

        assertEquals(
                "Segundo chamado",
                primeira.itens().get(1).getTitulo());

        assertEquals(3L, primeira.totalElementos());
        assertEquals(2L, primeira.totalPaginas());

        assertEquals(1, segunda.itens().size());

        assertEquals(
                "Primeiro chamado",
                segunda.itens().get(0).getTitulo());

        assertTrue(foraDoIntervalo.itens().isEmpty());
        assertEquals(3L, foraDoIntervalo.totalElementos());
    }

    @Test
    void deveCombinarFiltrosAntesDePaginarNoBanco()
            throws SQLException {

        gerencia.cadastrarChamado(
                "Instalação de software", "Bruno",
                Prioridade.BAIXA, "Descrição");

        gerencia.cadastrarChamado(
                "Instalação de sistema", "Carlos",
                Prioridade.BAIXA, "Descrição");

        gerencia.cadastrarChamado(
                "Instalação de impressora", "Maria",
                Prioridade.ALTA, "Descrição");

        gerencia.cadastrarChamado(
                "Instalação de rede", "João",
                Prioridade.BAIXA, "Descrição");

        int idRede = gerencia.listarChamados().get(3).getId();

        gerencia.alterarStatusChamado(
                idRede, Status.EM_ATENDIMENTO);

        Pagina<Chamado> resultado = gerencia.listarChamadosPaginados(
                0,
                1,
                "INSTALACAO",
                Status.ABERTO,
                Prioridade.BAIXA);

        assertEquals(1, resultado.itens().size());

        assertEquals(2L, resultado.totalElementos());

        assertEquals(2L, resultado.totalPaginas());

        assertEquals(
                "Instalação de sistema",
                resultado.itens().get(0).getTitulo());

        assertEquals(
                Prioridade.BAIXA,
                resultado.itens().get(0).getPrioridade());

        assertEquals(
                Status.ABERTO,
                resultado.itens().get(0).getStatus());
    }

    @Test
    void devePesquisarPorIdESolicitanteNoBanco()
            throws SQLException {

        int id = cadastrarChamadoValido();

        Pagina<Chamado> porId = gerencia.listarChamadosPaginados(
                0,
                10,
                String.valueOf(id),
                null,
                null);

        Pagina<Chamado> porSolicitante = gerencia.listarChamadosPaginados(
                0, 10, "bruno", null, null);

        assertEquals(1, porId.itens().size());

        assertEquals(
                id,
                porId.itens().get(0).getId());

        assertEquals(1, porSolicitante.itens().size());

        assertEquals(
                "Bruno",
                porSolicitante.itens().get(0).getSolicitante());
    }

    @Test
    void deveTratarCaracteresEspeciaisComoTextoNoBanco()
            throws SQLException {

        gerencia.cadastrarChamado(
                "Teste 100%_!",
                "Bruno",
                Prioridade.MEDIA,
                "Descrição");

        gerencia.cadastrarChamado(
                "Outro chamado",
                "Carlos",
                Prioridade.ALTA,
                "Descrição");

        Pagina<Chamado> resultado = gerencia.listarChamadosPaginados(
                0, 10, "%_!", null, null);

        assertEquals(1L, resultado.totalElementos());

        assertEquals(
                "Teste 100%_!",
                resultado.itens().get(0).getTitulo());
    }

    @Test
    void deveRetornarPaginaSemResultadosNoBanco()
            throws SQLException {

        cadastrarChamadoValido();

        Pagina<Chamado> resultado = gerencia.listarChamadosPaginados(
                0, 10, "xyz999", null, null);

        assertTrue(resultado.itens().isEmpty());

        assertEquals(0L, resultado.totalElementos());

        assertEquals(0L, resultado.totalPaginas());
    }

    @Test
    void deveObterResumoDosStatusNoBanco()
            throws SQLException {

        assertEquals(
                new ResumoChamados(0, 0, 0, 0, 0),
                gerencia.obterResumo());

        for (int i = 0; i < 4; i++) {

            gerencia.cadastrarChamado(
                    "Chamado " + i,
                    "Bruno",
                    Prioridade.MEDIA,
                    "Descrição");
        }

        ArrayList<Chamado> lista = gerencia.listarChamados();

        int segundoId = lista.get(1).getId();
        int terceiroId = lista.get(2).getId();
        int quartoId = lista.get(3).getId();

        gerencia.alterarStatusChamado(
                segundoId, Status.EM_ATENDIMENTO);

        gerencia.alterarStatusChamado(
                terceiroId, Status.EM_ATENDIMENTO);

        gerencia.alterarStatusChamado(
                terceiroId, Status.RESOLVIDO);

        gerencia.alterarStatusChamado(
                quartoId, Status.EM_ATENDIMENTO);

        gerencia.alterarStatusChamado(
                quartoId, Status.RESOLVIDO);

        gerencia.encerrarChamado(quartoId);

        ResumoChamados resumo = gerencia.obterResumo();

        assertEquals(4L, resumo.total());
        assertEquals(1L, resumo.abertos());
        assertEquals(1L, resumo.atendimento());
        assertEquals(1L, resumo.resolvidos());
        assertEquals(1L, resumo.encerrados());
    }
}