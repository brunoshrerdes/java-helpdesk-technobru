package test;

import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;

import java.util.ArrayList;

import br.com.technobru.helpdesk.dao.ChamadoDAO;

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
            prioridade, descricao
        );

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
            "Chamado não encontrado!"
        );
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
            "Chamado não encontrado!"
        );
    }

    private Chamado copiarChamado(Chamado chamado) {

        return new Chamado(
            chamado.getId(),
            chamado.getTitulo(),
            chamado.getSolicitante(),
            chamado.getPrioridade(),
            chamado.getDescricao(),
            chamado.getStatus()
        );
    }
}