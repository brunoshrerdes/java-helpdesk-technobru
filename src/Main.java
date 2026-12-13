import java.util.ArrayList;
import model.Chamado;
import model.Prioridade;
import service.GerenciadorChamados;
import java.util.Scanner;
import model.Status;

public class Main {
    public static void main(String[] args) {
        GerenciadorChamados gerencia = new GerenciadorChamados();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            // Valida se a opção do menu é valida. Se o dado inserido não for valido é
            // descartada e retorna para o menu(while)
            if (!scanner.hasNextInt()) {
                System.out.println("\nInforme uma opção valida!!\n");
                scanner.nextLine();
                continue;
            }
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    try {
                        System.out.println("CADASTRO DE CHAMADO");
                        System.out.print("Titulo: ");
                        String titulo = scanner.nextLine();
                        System.out.print("Solicitante: ");
                        String solicitante = scanner.nextLine();
                        System.out.print("Prioridade (ALTA | MEDIA | BAIXA): ");
                        String prioridade = scanner.nextLine().trim().toUpperCase(); // Deixa todo texto em caixa alta
                        Prioridade nivel;
                        try { // Validação da prioridade retornando mensagem de exceção se nao for valida
                            nivel = Prioridade.valueOf(prioridade);
                        } catch (IllegalArgumentException e) {
                            throw new IllegalArgumentException("\nPrioridade inválida!\n");
                        }
                        System.out.print("Descrição: ");
                        String descricao = scanner.nextLine();
                        gerencia.cadastrarChamado(titulo, solicitante, nivel, descricao); // variavel nivel = prioridade
                        System.out.println("\nChamado Registrado com sucesso!\n");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                case 2:
                    System.out.println("Listar chamados");
                    ArrayList<Chamado> lista = gerencia.listarChamados();
                    if (lista.isEmpty()) {
                        System.out.println("\nNenhum chamado cadastrado!\n");
                    } else {
                        for (Chamado chamado : lista) {
                            exibirChamado(chamado);
                        }
                    }
                    break;
                case 3:
                    try {
                        System.out.println("Buscar chamado por ID");
                        System.out.println("Informe o ID: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("\nInforme um ID válido\n");
                            scanner.nextLine();
                            break;
                        }
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        Chamado encontrado = gerencia.buscarChamadoPorId(id);
                        exibirChamado(encontrado);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("ALTERAÇÃO DE STATUS");
                    try {
                        System.out.println("Informe o ID: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("\nInforme um ID válido!\n");
                            scanner.nextLine();
                            break;
                        }
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Informe o novo Status: ");
                        // Deixa em caixa alta(toUpperCase) e Substitui o espaço na string por
                        // "_"(.replace(" ", "_"))
                        String novoStatus = scanner.nextLine().trim().toUpperCase().replace(" ", "_");
                        Status statusConvertido;
                        try {
                            statusConvertido = Status.valueOf(novoStatus);
                        } catch (IllegalArgumentException e) {
                            throw new IllegalArgumentException("\nStatus invelido!\n");
                        }
                        gerencia.alterarStatusChamado(id, statusConvertido);
                        System.out.println("\nAlteração realizada com sucesso!\n");
                    } catch (IllegalArgumentException e) {
                        System.out.println((e.getMessage()));
                    }
                    break;
                case 5:
                    System.out.println("ENCERRAMENTO DE CHAMADO");
                    try {
                        System.out.println("Informe o ID: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("\nInforme um ID válido!\n");
                            scanner.nextLine();
                            break;
                        }
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        gerencia.encerrarChamado(id);
                        System.out.println("\nChamado encerrado com sucesso!\n");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("\nSair do sistema\n");
                    break;
                default:
                    System.out.println("\nOpção inválida!\n");
                    break;
            }
        }
        System.out.println("\nSistema encerrado!\n");
        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("====================================================");
        System.out.println("    TECHNOBRU HELP DESK    ");
        System.out.println("====================================================");
        System.out.println("[1] Cadastrar chamado");
        System.out.println("[2] Listar chamados");
        System.out.println("[3] Buscar chamado por ID");
        System.out.println("[4] Alterar status do chamado");
        System.out.println("[5] Encerrar chamado");
        System.out.println("[0] Sair do sistema\n");
        System.out.println("Olá, O que você quer fazer? Digite a opção correspondente.");
    }

    // Metodo responsavel por exibir a listagem dos chamados e a busca de chamado
    // por ID
    private static void exibirChamado(Chamado chamado) {
        System.out.println("ID: " + chamado.getId());
        System.out.println("Título: " + chamado.getTitulo());
        System.out.println("Solicitante: " + chamado.getSolicitante());
        System.out.println("Prioridade: " + chamado.getPrioridade());
        System.out.println("Descrição: " + chamado.getDescricao());
        System.out.println("Status: " + chamado.getStatus().name().replace("_", " "));
        System.out.println("--------------------------------");
    }
}