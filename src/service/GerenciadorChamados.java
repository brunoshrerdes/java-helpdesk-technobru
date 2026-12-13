package service;
import model.Prioridade;
import java.util.ArrayList;
import model.Chamado;
import model.Status;
public class GerenciadorChamados {
    private ArrayList<Chamado> chamados = new ArrayList<>();
    private int proximoId = 1;

    public void cadastrarChamado(String titulo, String solicitante, Prioridade prioridade, String descricao) {
        Chamado chamado = new Chamado(proximoId, titulo, solicitante, prioridade, descricao);
        chamados.add(chamado);
        proximoId++;
    }

    public ArrayList<Chamado> listarChamados() {
        return new ArrayList<>(chamados);
    }

    public Chamado buscarChamadoPorId(int id) {
        for (Chamado chamado : chamados) {
            if (id == chamado.getId()) {
                return chamado;
            }
        }
        throw new IllegalArgumentException("\nChamado não encontrado!\n");
    }

    public void alterarStatusChamado(int id, Status novoStatus) {
        // Buscar o chamado pelo ID
        Chamado encontrado = buscarChamadoPorId(id);
        // Alterar o status do chamado encontrado
        encontrado.alterarStatus(novoStatus);
    }

    public void encerrarChamado(int id) {
        Chamado chamado = buscarChamadoPorId(id);
        chamado.encerrarChamado();
    }
}
