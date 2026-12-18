package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import config.ConexaoBanco;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertThrows;
import model.Chamado;
import model.Prioridade;
import model.Status;
import service.GerenciadorChamados;
import java.util.ArrayList;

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

        assertThrows(IllegalArgumentException.class, () -> {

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

        assertEquals(
                Status.EM_ATENDIMENTO,
                atualizado.getStatus());
    }

    @Test
    void deveImpedirPersistenciaDeCadastroInvalido()
            throws SQLException {

        assertThrows(IllegalArgumentException.class, () -> {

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

        assertThrows(IllegalArgumentException.class, () -> {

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
}