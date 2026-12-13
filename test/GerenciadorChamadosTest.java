package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import model.Chamado;
import model.Prioridade;
import model.Status;
import service.GerenciadorChamados;

public class GerenciadorChamadosTest {

    private GerenciadorChamados gerencia;

    // Executado antes de cada teste
    @BeforeEach
    void prepararTeste() {
        gerencia = new GerenciadorChamados();
    }

    // Método auxiliar para cadastrar um chamado válido
    private void cadastrarChamadoValido() {
        gerencia.cadastrarChamado(
            "Problema na impressora",
            "Bruno",
            Prioridade.ALTA,
            "Impressora não funciona"
        );
    }

    // TESTES DE CADASTRO

    @Test
    void deveCadastrarChamado() {
        cadastrarChamadoValido();

        assertEquals(1, gerencia.listarChamados().size());

        Chamado chamado = gerencia.buscarChamadoPorId(1);

        assertEquals("Problema na impressora", chamado.getTitulo());
        assertEquals("Bruno", chamado.getSolicitante());
        assertEquals(Prioridade.ALTA, chamado.getPrioridade());
        assertEquals(Status.ABERTO, chamado.getStatus());
    }

    @Test
    void deveGerarIdsSequenciais() {
        cadastrarChamadoValido();
        cadastrarChamadoValido();
        cadastrarChamadoValido();

        assertEquals(1, gerencia.listarChamados().get(0).getId());
        assertEquals(2, gerencia.listarChamados().get(1).getId());
        assertEquals(3, gerencia.listarChamados().get(2).getId());
    }

    @Test
    void devePreservarIdAposCadastroInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            gerencia.cadastrarChamado(
                "",
                "Bruno",
                Prioridade.ALTA,
                "Descrição"
            );
        });

        assertTrue(gerencia.listarChamados().isEmpty());

        cadastrarChamadoValido();

        assertEquals(1, gerencia.listarChamados().get(0).getId());
    }

    // TESTES DE BUSCA E LISTAGEM

    @Test
    void deveRetornarListaVazia() {
        assertTrue(gerencia.listarChamados().isEmpty());
    }

    @Test
    void deveBuscarChamadoPorId() {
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
    void deveProtegerListaInterna() {
        cadastrarChamadoValido();

        gerencia.listarChamados().clear();

        assertEquals(1, gerencia.listarChamados().size());
    }

    // TESTES DE ALTERAÇÃO E ENCERRAMENTO

    @Test
    void deveAlterarStatusDoChamado() {
        cadastrarChamadoValido();

        gerencia.alterarStatusChamado(
            1, Status.EM_ATENDIMENTO
        );

        assertEquals(
            Status.EM_ATENDIMENTO,
            gerencia.buscarChamadoPorId(1).getStatus()
        );
    }

    @Test
    void deveImpedirTransicaoInvalida() {
        cadastrarChamadoValido();

        assertThrows(IllegalArgumentException.class, () -> {
            gerencia.alterarStatusChamado(
                1, Status.RESOLVIDO
            );
        });

        assertEquals(
            Status.ABERTO,
            gerencia.buscarChamadoPorId(1).getStatus()
        );
    }

    @Test
    void deveEncerrarChamadoResolvido() {
        cadastrarChamadoValido();

        gerencia.alterarStatusChamado(
            1, Status.EM_ATENDIMENTO
        );

        gerencia.alterarStatusChamado(
            1, Status.RESOLVIDO
        );

        gerencia.encerrarChamado(1);

        assertEquals(
            Status.ENCERRADO,
            gerencia.buscarChamadoPorId(1).getStatus()
        );
    }
}