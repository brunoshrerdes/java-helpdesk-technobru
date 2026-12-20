
package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;

public class ChamadoTest {

    // Método auxiliar para criar um chamado válido
    private Chamado criarChamado() {
        return new Chamado(
                1,
                "Problema na impressora",
                "Bruno",
                Prioridade.ALTA,
                "Impressora não funciona");
    }

    // TESTES DE CRIAÇÃO

    @Test
    void deveCriarChamadoComStatusAberto() {
        Chamado chamado = criarChamado();
        assertEquals(Status.ABERTO, chamado.getStatus());
    }

    @Test
    void deveArmazenarDadosCorretamente() {
        Chamado chamado = criarChamado();

        assertEquals(1, chamado.getId());
        assertEquals("Problema na impressora", chamado.getTitulo());
        assertEquals("Bruno", chamado.getSolicitante());
        assertEquals(Prioridade.ALTA, chamado.getPrioridade());
        assertEquals("Impressora não funciona", chamado.getDescricao());
    }

    // TESTES DE VALIDAÇÃO

    @Test
    void deveImpedirIdZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(0, "Teste", "Bruno",
                    Prioridade.ALTA, "Descrição");
        });
    }

    @Test
    void deveImpedirIdNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(-1, "Teste", "Bruno",
                    Prioridade.ALTA, "Descrição");
        });
    }

    @Test
    void deveImpedirTituloVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(1, "", "Bruno",
                    Prioridade.ALTA, "Descrição");
        });
    }

    @Test
    void deveImpedirTituloNulo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(1, null, "Bruno",
                    Prioridade.ALTA, "Descrição");
        });
    }

    @Test
    void deveImpedirSolicitanteVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(1, "Teste", "",
                    Prioridade.ALTA, "Descrição");
        });
    }

    @Test
    void deveImpedirSolicitanteNulo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(1, "Teste", null,
                    Prioridade.ALTA, "Descrição");
        });
    }

    @Test
    void deveImpedirPrioridadeNula() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(1, "Teste", "Bruno",
                    null, "Descrição");
        });
    }

    @Test
    void deveImpedirDescricaoVazia() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(1, "Teste", "Bruno",
                    Prioridade.ALTA, "");
        });
    }

    @Test
    void deveImpedirDescricaoNula() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Chamado(1, "Teste", "Bruno",
                    Prioridade.ALTA, null);
        });
    }

    // TESTES DE ALTERAÇÃO DE ATRIBUTOS

    @Test
    void deveAlterarPrioridade() {
        Chamado chamado = criarChamado();

        chamado.setPrioridade(Prioridade.BAIXA);

        assertEquals(Prioridade.BAIXA, chamado.getPrioridade());
    }

    @Test
    void deveAlterarDescricao() {
        Chamado chamado = criarChamado();

        chamado.setDescricao("Nova descrição");

        assertEquals("Nova descrição", chamado.getDescricao());
    }

    // TESTES DE TRANSIÇÃO DE STATUS

    @Test
    void devePermitirInicioDoAtendimento() {
        Chamado chamado = criarChamado();

        chamado.alterarStatus(Status.EM_ATENDIMENTO);

        assertEquals(Status.EM_ATENDIMENTO, chamado.getStatus());
    }

    @Test
    void devePermitirResolucao() {
        Chamado chamado = criarChamado();

        chamado.alterarStatus(Status.EM_ATENDIMENTO);
        chamado.alterarStatus(Status.RESOLVIDO);

        assertEquals(Status.RESOLVIDO, chamado.getStatus());
    }

    @Test
    void devePermitirEncerramento() {
        Chamado chamado = criarChamado();

        chamado.alterarStatus(Status.EM_ATENDIMENTO);
        chamado.alterarStatus(Status.RESOLVIDO);
        chamado.encerrarChamado();

        assertEquals(Status.ENCERRADO, chamado.getStatus());
    }

    @Test
    void deveImpedirResolucaoDireta() {
        Chamado chamado = criarChamado();

        assertThrows(IllegalArgumentException.class, () -> {
            chamado.alterarStatus(Status.RESOLVIDO);
        });

        assertEquals(Status.ABERTO, chamado.getStatus());
    }

    @Test
    void deveImpedirEncerramentoDireto() {
        Chamado chamado = criarChamado();

        assertThrows(IllegalArgumentException.class, () -> {
            chamado.encerrarChamado();
        });

        assertEquals(Status.ABERTO, chamado.getStatus());
    }

    @Test
    void deveImpedirReabertura() {
        Chamado chamado = criarChamado();

        chamado.alterarStatus(Status.EM_ATENDIMENTO);
        chamado.alterarStatus(Status.RESOLVIDO);
        chamado.encerrarChamado();

        assertThrows(IllegalArgumentException.class, () -> {
            chamado.alterarStatus(Status.ABERTO);
        });

        assertEquals(Status.ENCERRADO, chamado.getStatus());
    }

    @Test
    void deveImpedirStatusNulo() {
        Chamado chamado = criarChamado();

        assertThrows(IllegalArgumentException.class, () -> {
            chamado.alterarStatus(null);
        });

        assertEquals(Status.ABERTO, chamado.getStatus());
    }

    @Test
    void deveCriarChamadoSemIdDefinitivo() {

        Chamado chamado = new Chamado(
                "Computador lento",
                "Bruno",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão");

        assertEquals(0, chamado.getId());
    }

    @Test
    void deveCriarChamadoSemIdComStatusAberto() {

        Chamado chamado = new Chamado(
                "Computador lento",
                "Bruno",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão");

        assertEquals(Status.ABERTO, chamado.getStatus());
    }

    @Test
    void deveImpedirTituloVazioEmChamadoSemId() {

        assertThrows(IllegalArgumentException.class, () -> {

            new Chamado(
                    "",
                    "Bruno",
                    Prioridade.MEDIA,
                    "Sistema apresenta lentidão");
        });
    }

    @Test
    void devePreservarIdDoChamadoRecuperado() {

        Chamado chamado = new Chamado(
                10,
                "Computador lento",
                "Bruno",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão",
                Status.EM_ATENDIMENTO);

        assertEquals(10, chamado.getId());
    }

    @Test
    void devePreservarStatusEmAtendimento() {

        Chamado chamado = new Chamado(
                10,
                "Computador lento",
                "Bruno",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão",
                Status.EM_ATENDIMENTO);

        assertEquals(
                Status.EM_ATENDIMENTO,
                chamado.getStatus());
    }

    @Test
    void devePreservarStatusEncerrado() {

        Chamado chamado = new Chamado(
                10,
                "Computador lento",
                "Bruno",
                Prioridade.MEDIA,
                "Sistema apresenta lentidão",
                Status.ENCERRADO);

        assertEquals(
                Status.ENCERRADO,
                chamado.getStatus());
    }

    @Test
    void deveImpedirStatusNuloNaReconstrucao() {

        assertThrows(IllegalArgumentException.class, () -> {

            new Chamado(
                    10,
                    "Computador lento",
                    "Bruno",
                    Prioridade.MEDIA,
                    "Sistema apresenta lentidão",
                    null);
        });
    }
}
