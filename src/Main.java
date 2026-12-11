import model.Chamado;

public class Main {
    public static void main(String[] args) {

        System.out.println("====================================================");
        System.out.println("    TechnoBru HELP DESK    ");
        System.out.println("====================================================");

        try {

            // Instanciar o chamado
            Chamado chamado = new Chamado(1, "Computador não liga", "Carlos", "ALTA","Computador não apresenta sinal de energia");

            System.out.println("ID: " + chamado.getId());
            System.out.println("Título: " + chamado.getTitulo());
            System.out.println("Solicitante: " + chamado.getSolicitante());
            System.out.println("Prioridade: " + chamado.getPrioridade());
            System.out.println("Descrição: " + chamado.getDescricao());
            System.out.println("Status: " + chamado.getStatus());
            

        } catch (IllegalArgumentException e) {

            // Exibir a mensagem da exceção
            System.out.println(e.getMessage());
        }

    }
}