package model;

public class Chamado {
    // Atributos da Classe
    private int id;
    private String titulo;
    private String descricao;
    private String solicitante;
    private Prioridade prioridade;
    private String status = "ABERTO";

    // Construtor
    public Chamado(int id, String titulo, String solicitante, Prioridade prioridade, String descricao) {
        validarId(id);
        this.id = id;
        validarTitulo(titulo);
        this.titulo = titulo;
        validarSolicitante(solicitante);
        this.solicitante = solicitante;
        setPrioridade(prioridade);
        setDescricao(descricao);
    }

    // Metodos / Getters e Setters / Validações
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public String getStatus() {
        return status;
    }
    // Impede que uma prioridade nula seja atribuída ao chamado.
    public void setPrioridade(Prioridade prioridade) {
        if (prioridade == null) {
            throw new IllegalArgumentException("\nPrioridade inválida!\n");
        }
        this.prioridade = prioridade;
    }

    public void setDescricao(String descricao) {

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("\nÉ necessário adicionar uma descrição!\n");
        }
        this.descricao = descricao;
    }

    // Metodo para alterar status do chamado. Exemplo ABERTO direto para RESOLVIDO,
    // não é permitido.
    // Antes precisa passar pelos outros status
    public void alterarStatus(String novoStatus) {
        if ("ABERTO".equals(this.status) && "EM ANDAMENTO".equals(novoStatus)) {
            // Atualizar status
            this.status = novoStatus;
        } else if ("EM ANDAMENTO".equals(this.status) && "RESOLVIDO".equals(novoStatus)) {
            // Atualizar status
            this.status = novoStatus;
        } else if ("RESOLVIDO".equals(this.status) && "ENCERRADO".equals(novoStatus)) {
            // Atualizar status
            this.status = novoStatus;
        } else {
            // Lançar exceção
            throw new IllegalArgumentException("\nTransição de status inválida!\n");
        }
    }

    public void encerrarChamado() {
        this.alterarStatus("ENCERRADO");
    }

    private void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("\nID inválido!\n");
        }
    }

    private void validarTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("\nNão é permitido Título em Branco!\n");
        }
    }

    private void validarSolicitante(String solicitante) {
        if (solicitante == null || solicitante.isBlank()) {
            throw new IllegalArgumentException("\nNão é permitido o nome do solicitante em branco!\n");
        }
    }
}