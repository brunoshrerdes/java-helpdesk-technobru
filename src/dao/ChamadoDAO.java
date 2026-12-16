package dao;
import config.ConexaoBanco;
import model.Prioridade;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.Chamado;
import model.Status;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ChamadoDAO {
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

    public ArrayList<Chamado> listarChamados() throws SQLException {
        ArrayList<Chamado> chamados = new ArrayList<>();
        String sql = "SELECT * FROM chamados ORDER BY id";
        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Chamado chamado = new Chamado(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("solicitante"),
                        Prioridade.valueOf(rs.getString("prioridade")),
                        rs.getString("descricao"),
                        Status.valueOf(rs.getString("status")));
                chamados.add(chamado);
            }
        }
        return chamados;
    }

    public Chamado buscarChamadoPorId(int id) throws SQLException {
        String sql = "SELECT * FROM chamados WHERE id = ?";
        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Chamado chamado = new Chamado(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            rs.getString("solicitante"),
                            Prioridade.valueOf(rs.getString("prioridade")),
                            rs.getString("descricao"),
                            Status.valueOf(rs.getString("status")));
                    return chamado;
                }
            }
        }
        throw new IllegalArgumentException("Chamado não encontrado!");
    }

    public void alterarStatus(int id, Status novoStatus) throws SQLException {
        String sql = "UPDATE chamados SET status = ? WHERE id = ?";
        try (
                Connection conexao = ConexaoBanco.conectar();
                PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, novoStatus.name());
            stmt.setInt(2, id);
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas == 0) {
                throw new IllegalArgumentException("Chamado não encontrado!");
            }
        }
    }
}