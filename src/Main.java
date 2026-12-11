import java.util.ArrayList;

import model.Chamado;
import service.GerenciadorChamados;

public class Main {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("    TechnoBru HELP DESK    ");
        System.out.println("====================================================");
        try {
            GerenciadorChamados gerencia = new GerenciadorChamados();
            gerencia.cadastrarChamado("Sem energia", "Raissa", "ALTA", "Estamos semenergia no prédio");
            gerencia.cadastrarChamado("Computador não liga", "Carlos", "ALTA", "Fonte comdefeito");
            gerencia.cadastrarChamado("Erro na impressora", "Pedro", "MEDIA", "Impressoranão imprime");
            gerencia.alterarStatusChamado(2, "EM ANDAMENTO");
            gerencia.alterarStatusChamado(2, "RESOLVIDO");
            gerencia.encerrarChamado(2);

            ArrayList<Chamado> lista = gerencia.listarChamados();
            if (lista.isEmpty()) {
                System.out.println("Nenhum chamado cadastrado!");
            } else {
                for (Chamado chamado : lista) {
                    System.out.println("ID: " + chamado.getId());
                    System.out.println("Título: " + chamado.getTitulo());
                    System.out.println("Solicitante: " + chamado.getSolicitante());
                    System.out.println("Prioridade: " + chamado.getPrioridade());
                    System.out.println("Descrição: " + chamado.getDescricao());
                    System.out.println("Status: " + chamado.getStatus());
                    System.out.println("--------------------------------");
                }
            }
        } catch (IllegalArgumentException e) {
            // Exibir a mensagem da exceção
            System.out.println(e.getMessage());
        }
    }
}