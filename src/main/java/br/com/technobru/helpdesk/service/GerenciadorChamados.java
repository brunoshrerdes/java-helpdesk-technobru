package br.com.technobru.helpdesk.service;

import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.Status;
import java.util.ArrayList;
import br.com.technobru.helpdesk.dao.ChamadoDAO;
import java.sql.SQLException;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import br.com.technobru.helpdesk.exception.DadosChamadoInvalidosException;
import br.com.technobru.helpdesk.model.Pagina;
import br.com.technobru.helpdesk.model.ResumoChamados;

@Service
public class GerenciadorChamados {

    private final ChamadoDAO dao;

    public void cadastrarChamado(String titulo, String solicitante, Prioridade prioridade, String descricao)
            throws SQLException {

        Chamado chamado;

        // Validar os dados antes de enviar ao banco
        try {
            chamado = new Chamado(titulo, solicitante, prioridade, descricao);
        } catch (IllegalArgumentException e) {
            throw new DadosChamadoInvalidosException(e.getMessage());
        }
        dao.cadastrarChamado(chamado.getTitulo(), chamado.getSolicitante(), chamado.getPrioridade(),
                chamado.getDescricao());
    }

    // Construtor utilizado pela aplicação
    public GerenciadorChamados() {
        this(new ChamadoDAO());
    }

    @Autowired // Construtor com injeção de dependência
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

        if (id <= 0) {
            throw new DadosChamadoInvalidosException("ID inválido!");
        }

        return dao.buscarChamadoPorId(id);
    }

    public void alterarStatusChamado(int id, Status novoStatus)
            throws SQLException {

        if (novoStatus == null) {
            throw new DadosChamadoInvalidosException("Status inválido!");
        }
        Chamado encontrado = buscarChamadoPorId(id);
        encontrado.alterarStatus(novoStatus);
        dao.alterarStatus(encontrado.getId(), encontrado.getStatus());
    }

    public void encerrarChamado(int id) throws SQLException {
        alterarStatusChamado(id, Status.ENCERRADO);
    }

    public Pagina<Chamado> listarChamadosPaginados(
            int pagina,
            int tamanho,
            String pesquisa,
            Status status,
            Prioridade prioridade)
            throws SQLException {

        if (pagina < 0) {

            throw new DadosChamadoInvalidosException(
                    "O número da página não pode ser negativo.");
        }

        if (tamanho < 1 || tamanho > 50) {

            throw new DadosChamadoInvalidosException(
                    "O tamanho da página deve estar entre 1 e 50.");
        }

        String pesquisaNormalizada = pesquisa == null ? "" : pesquisa.strip();

        return dao.listarChamadosPaginados(
                pagina,
                tamanho,
                pesquisaNormalizada,
                status,
                prioridade);
    }

    public ResumoChamados obterResumo()
            throws SQLException {

        return dao.obterResumo();
    }
}
