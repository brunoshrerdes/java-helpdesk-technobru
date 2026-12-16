package service;

import dao.ChamadoDAO;
import model.Prioridade;
import model.Chamado;
import model.Status;
import java.util.ArrayList;
import java.sql.SQLException;

public class GerenciadorChamados {

    private final ChamadoDAO dao;

    public void cadastrarChamado(String titulo, String solicitante, Prioridade prioridade, String descricao)
            throws SQLException {

        // Validar os dados antes de enviar ao banco
        Chamado chamado = new Chamado(titulo, solicitante, prioridade, descricao);

        dao.cadastrarChamado(chamado.getTitulo(), chamado.getSolicitante(), chamado.getPrioridade(),
                chamado.getDescricao());
    }

    // Construtor utilizado pela aplicação
    public GerenciadorChamados() {
        this(new ChamadoDAO());
    }

    // Construtor com injeção de dependência
    public GerenciadorChamados(ChamadoDAO dao) {
        if (dao == null) {
            throw new IllegalArgumentException("DAO inválido!");
        }
        this.dao = dao;
    }

    public ArrayList<Chamado> listarChamados() throws SQLException {
        return dao.listarChamados();
    }

    public Chamado buscarChamadoPorId(int id) throws SQLException {
        return dao.buscarChamadoPorId(id);
    }

    public void alterarStatusChamado(int id, Status novoStatus) throws SQLException {
        // Buscar o chamado no banco
        Chamado encontrado = buscarChamadoPorId(id);
        // Validar a transição de status
        encontrado.alterarStatus(novoStatus);
        // Persistir o novo status
        dao.alterarStatus(encontrado.getId(), encontrado.getStatus());
    }

    public void encerrarChamado(int id) throws SQLException {
        alterarStatusChamado(id, Status.ENCERRADO);
    }
}
