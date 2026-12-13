package model;

public class Chamado {
    // Atributos da Classe
    private int id;
    private String titulo;
    private String descricao;
    private String solicitante;
    private Prioridade prioridade;
    private Status status = Status.ABERTO;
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
    public Status getStatus() {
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
    public void alterarStatus(Status novoStatus) {
        if (this.status == Status.ABERTO && novoStatus == Status.EM_ATENDIMENTO) {
            this.status = novoStatus; // Se o status atual(this.status) for ABERTO & novo status for EM ATENDIMENTO, executa alteração do status
        } else if (this.status == Status.EM_ATENDIMENTO && novoStatus == Status.RESOLVIDO) {
            this.status = novoStatus;
        } else if (this.status == Status.RESOLVIDO && novoStatus == Status.ENCERRADO) {
            this.status = novoStatus;
        } else {
            // Se o novo status nao for valido, lança a mensagem de exceção
            throw new IllegalArgumentException("\nTransição de status inválida!\n");
        }
    }
    public void encerrarChamado() {
        this.alterarStatus(Status.ENCERRADO);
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