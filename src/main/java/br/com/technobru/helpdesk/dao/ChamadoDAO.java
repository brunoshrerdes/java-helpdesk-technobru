package br.com.technobru.helpdesk.dao;

import br.com.technobru.helpdesk.config.ConexaoBanco;
import br.com.technobru.helpdesk.exception.ChamadoNaoEncontradoException;
import br.com.technobru.helpdesk.model.Chamado;
import br.com.technobru.helpdesk.model.Pagina;
import br.com.technobru.helpdesk.model.Prioridade;
import br.com.technobru.helpdesk.model.ResumoChamados;
import br.com.technobru.helpdesk.model.Status;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class ChamadoDAO {

    // Cadastro de chamados

    public void cadastrarChamado(
            String titulo,
            String solicitante,
            Prioridade prioridade,
            String descricao) throws SQLException {

        String sql = "INSERT INTO chamados "
                + "(titulo, descricao, solicitante, prioridade) "
                + "VALUES (?, ?, ?, ?)";

        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setString(2, descricao);
            stmt.setString(3, solicitante);
            stmt.setString(4, prioridade.name());

            stmt.executeUpdate();
        }
    }

    // Listagem de chamados

    public ArrayList<Chamado> listarChamados()
            throws SQLException {

        ArrayList<Chamado> chamados = new ArrayList<>();

        String sql = "SELECT * FROM chamados ORDER BY id";

        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                chamados.add(mapearChamado(rs));
            }
        }

        return chamados;
    }

    // Consulta por ID

    public Chamado buscarChamadoPorId(int id)
            throws SQLException {

        String sql = "SELECT * FROM chamados WHERE id = ?";

        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    return mapearChamado(rs);
                }
            }
        }

        throw new ChamadoNaoEncontradoException(
                "Chamado não encontrado!");
    }

    // Alteração de status

    public void alterarStatus(int id, Status novoStatus)
            throws SQLException {

        String sql = "UPDATE chamados SET status = ? WHERE id = ?";

        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, novoStatus.name());
            stmt.setInt(2, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas == 0) {

                throw new IllegalArgumentException(
                        "Chamado não encontrado!");
            }
        }
    }

    // Listagem paginada e filtros

    public Pagina<Chamado> listarChamadosPaginados(
            int pagina,
            int tamanho,
            String pesquisa,
            Status status,
            Prioridade prioridade)
            throws SQLException {

        List<Chamado> chamados = new ArrayList<>();

        List<String> parametros = new ArrayList<>();

        StringBuilder filtros = new StringBuilder(" WHERE 1 = 1");

        // Pesquisa por ID, título ou solicitante

        if (pesquisa != null && !pesquisa.isBlank()) {

            String termo = "%" + pesquisa
                    .replace("!", "!!")
                    .replace("%", "!%")
                    .replace("_", "!_") + "%";

            filtros.append(
                    " AND (CAST(id AS CHAR) LIKE ? ESCAPE '!'"
                            + " OR CONVERT(titulo USING utf8mb4)"
                            + " COLLATE utf8mb4_0900_ai_ci LIKE ? ESCAPE '!'"
                            + " OR CONVERT(solicitante USING utf8mb4)"
                            + " COLLATE utf8mb4_0900_ai_ci LIKE ? ESCAPE '!')");

            parametros.add(termo);
            parametros.add(termo);
            parametros.add(termo);
        }

        // Filtro por status

        if (status != null) {

            filtros.append(" AND status = ?");

            parametros.add(status.name());
        }

        // Filtro por prioridade

        if (prioridade != null) {

            filtros.append(" AND prioridade = ?");

            parametros.add(prioridade.name());
        }

        String sqlContagem = "SELECT COUNT(*) FROM chamados" + filtros;

        String sqlConsulta = "SELECT * FROM chamados" + filtros
                + " ORDER BY id DESC LIMIT ? OFFSET ?";

        long totalElementos = 0;

        long offset = (long) pagina * tamanho;

        try (Connection conexao = ConexaoBanco.conectar()) {

            // Contagem dos registros encontrados

            try (PreparedStatement stmt = conexao.prepareStatement(sqlContagem)) {

                preencherParametros(stmt, parametros);

                try (ResultSet rs = stmt.executeQuery()) {

                    if (rs.next()) {

                        totalElementos = rs.getLong(1);
                    }
                }
            }

            // Consulta dos registros da página

            try (PreparedStatement stmt = conexao.prepareStatement(sqlConsulta)) {

                int indice = preencherParametros(
                        stmt, parametros);

                stmt.setInt(indice++, tamanho);

                stmt.setLong(indice, offset);

                try (ResultSet rs = stmt.executeQuery()) {

                    while (rs.next()) {

                        chamados.add(mapearChamado(rs));
                    }
                }
            }
        }

        return new Pagina<>(
                chamados,
                pagina,
                tamanho,
                totalElementos);
    }

    // Resumo dos chamados para o dashboard

    public ResumoChamados obterResumo()
            throws SQLException {

        String sql = """
                SELECT
                    COUNT(*) AS total,

                    COUNT(CASE
                        WHEN status = 'ABERTO'
                        THEN 1
                    END) AS abertos,

                    COUNT(CASE
                        WHEN status = 'EM_ATENDIMENTO'
                        THEN 1
                    END) AS atendimento,

                    COUNT(CASE
                        WHEN status = 'RESOLVIDO'
                        THEN 1
                    END) AS resolvidos,

                    COUNT(CASE
                        WHEN status = 'ENCERRADO'
                        THEN 1
                    END) AS encerrados

                FROM chamados
                """;

        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {

                return new ResumoChamados(
                        rs.getLong("total"),
                        rs.getLong("abertos"),
                        rs.getLong("atendimento"),
                        rs.getLong("resolvidos"),
                        rs.getLong("encerrados"));
            }
        }

        return new ResumoChamados(0, 0, 0, 0, 0);
    }

    // Métodos auxiliares

    private Chamado mapearChamado(ResultSet rs)
            throws SQLException {

        return new Chamado(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("solicitante"),
                Prioridade.valueOf(rs.getString("prioridade")),
                rs.getString("descricao"),
                Status.valueOf(rs.getString("status")));
    }

    private int preencherParametros(
            PreparedStatement stmt,
            List<String> parametros)
            throws SQLException {

        int indice = 1;

        for (String parametro : parametros) {

            stmt.setString(indice, parametro);

            indice++;
        }

        return indice;
    }
    
}