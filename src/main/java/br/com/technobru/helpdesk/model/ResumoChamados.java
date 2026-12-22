package br.com.technobru.helpdesk.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.technobru.helpdesk.config.ConexaoBanco;
import br.com.technobru.helpdesk.model.Pagina;
import br.com.technobru.helpdesk.model.ResumoChamados;

public record ResumoChamados(
        long total,
        long abertos,
        long atendimento,
        long resolvidos,
        long encerrados) {

    private Chamado mapearChamado(ResultSet rs) throws SQLException {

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

        // Filtro por pesquisa

        if (pesquisa != null && !pesquisa.isBlank()) {

            String termo = "%" + pesquisa
                    .replace("!", "!!")
                    .replace("%", "!%")
                    .replace("_", "!_") + "%";

            filtros.append("""
                    AND (
                        CAST(id AS CHAR) LIKE ? ESCAPE '!'
                        OR CONVERT(titulo USING utf8mb4)
                            COLLATE utf8mb4_0900_ai_ci LIKE ? ESCAPE '!'
                        OR CONVERT(solicitante USING utf8mb4)
                            COLLATE utf8mb4_0900_ai_ci LIKE ? ESCAPE '!'
                    )
                    """.indent(1));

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

        // Consultas SQL

        String sqlContagem = "SELECT COUNT(*) FROM chamados" + filtros;

        String sqlConsulta = "SELECT * FROM chamados" + filtros
                + " ORDER BY id DESC LIMIT ? OFFSET ?";

        long totalElementos = 0;

        long offset = (long) pagina * tamanho;

        try (Connection conexao = ConexaoBanco.conectar()) {

            // Obter quantidade total de resultados

            try (PreparedStatement stmt = conexao.prepareStatement(sqlContagem)) {

                preencherParametros(stmt, parametros);

                try (ResultSet rs = stmt.executeQuery()) {

                    if (rs.next()) {

                        totalElementos = rs.getLong(1);
                    }
                }
            }

            // Obter somente os registros da página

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
            PreparedStatement stmt =
                    conexao.prepareStatement(sql);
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
}
