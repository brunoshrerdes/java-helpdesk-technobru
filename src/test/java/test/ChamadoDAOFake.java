package test;

import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;
import java.util.ArrayList;
import br.com.technobru.helpdesk.dao.ChamadoDAO;
import br.com.technobru.helpdesk.model.Pagina;
import br.com.technobru.helpdesk.model.ResumoChamados;
import java.util.List;
import java.util.Comparator;
import java.util.Locale;
import java.text.Normalizer;

public class ChamadoDAOFake extends ChamadoDAO {

    private final ArrayList<Chamado> chamados = new ArrayList<>();
    private int proximoId = 1;

    @Override
    public void cadastrarChamado(
            String titulo,
            String solicitante,
            Prioridade prioridade,
            String descricao) {

        Chamado chamado = new Chamado(
                proximoId, titulo, solicitante,
                prioridade, descricao);

        chamados.add(chamado);
        proximoId++;
    }

    @Override
    public ArrayList<Chamado> listarChamados() {

        ArrayList<Chamado> lista = new ArrayList<>();

        for (Chamado chamado : chamados) {
            lista.add(copiarChamado(chamado));
        }

        return lista;
    }

    @Override
    public Chamado buscarChamadoPorId(int id) {

        for (Chamado chamado : chamados) {
            if (chamado.getId() == id) {
                return copiarChamado(chamado);
            }
        }

        throw new IllegalArgumentException(
                "Chamado não encontrado!");
    }

    @Override
    public void alterarStatus(int id, Status novoStatus) {

        for (int i = 0; i < chamados.size(); i++) {

            Chamado chamado = chamados.get(i);

            if (chamado.getId() == id) {

                Chamado atualizado = new Chamado(
                        chamado.getId(),
                        chamado.getTitulo(),
                        chamado.getSolicitante(),
                        chamado.getPrioridade(),
                        chamado.getDescricao(),
                        novoStatus);

                chamados.set(i, atualizado);
                return;
            }
        }

        throw new IllegalArgumentException(
                "Chamado não encontrado!");
    }

    private Chamado copiarChamado(Chamado chamado) {

        return new Chamado(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getSolicitante(),
                chamado.getPrioridade(),
                chamado.getDescricao(),
                chamado.getStatus());
    }

    @Override
    public Pagina<Chamado> listarChamadosPaginados(
            int pagina,
            int tamanho,
            String pesquisa,
            Status status,
            Prioridade prioridade) {

        String termo = normalizarTexto(pesquisa);

        List<Chamado> filtrados = chamados.stream()

                .filter(chamado -> normalizarTexto(
                        String.valueOf(chamado.getId()))
                        .contains(termo)

                        || normalizarTexto(chamado.getTitulo())
                                .contains(termo)

                        || normalizarTexto(chamado.getSolicitante())
                                .contains(termo))

                .filter(chamado -> status == null
                        || chamado.getStatus() == status)

                .filter(chamado -> prioridade == null
                        || chamado.getPrioridade() == prioridade)

                .sorted(Comparator
                        .comparingInt(Chamado::getId)
                        .reversed())

                .toList();

        List<Chamado> itens = filtrados.stream()

                .skip((long) pagina * tamanho)

                .limit(tamanho)

                .map(this::copiarChamado)

                .toList();

        return new Pagina<>(
                itens,
                pagina,
                tamanho,
                filtrados.size());
    }

    @Override
    public ResumoChamados obterResumo() {

        return new ResumoChamados(

                chamados.size(),

                chamados.stream()
                        .filter(c -> c.getStatus() == Status.ABERTO)
                        .count(),

                chamados.stream()
                        .filter(c -> c.getStatus() == Status.EM_ATENDIMENTO)
                        .count(),

                chamados.stream()
                        .filter(c -> c.getStatus() == Status.RESOLVIDO)
                        .count(),

                chamados.stream()
                        .filter(c -> c.getStatus() == Status.ENCERRADO)
                        .count());
    }

    private String normalizarTexto(String texto) {

        String valor = texto == null ? "" : texto;

        return Normalizer.normalize(valor, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .strip();
    }
}