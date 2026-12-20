package br.com.technobru.helpdesk.model;

import java.nio.charset.StandardCharsets;

import br.com.technobru.helpdesk.exception.TransicaoStatusInvalidaException;

public class Chamado {
    // Atributos da Classe
    private int id;
    private String titulo;
    private String descricao;
    private String solicitante;
    private Prioridade prioridade;
    private Status status = Status.ABERTO;

    // Construtor
    public Chamado(String titulo, String solicitante, Prioridade prioridade, String descricao) {

        validarTitulo(titulo);
        this.titulo = titulo;

        validarSolicitante(solicitante);
        this.solicitante = solicitante;

        setPrioridade(prioridade);
        setDescricao(descricao);
    }

    // Construtor para chamados com ID
    public Chamado(int id, String titulo, String solicitante, Prioridade prioridade, String descricao) {
        this(titulo, solicitante, prioridade, descricao);
        validarId(id);
        this.id = id;
    }

    // Construtor para recuperação de chamados do banco
    public Chamado(int id, String titulo, String solicitante, Prioridade prioridade, String descricao, Status status) {
        this(id, titulo, solicitante, prioridade, descricao);
        if (status == null) {
            throw new IllegalArgumentException("Status inválido!");
        }
        this.status = status;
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

        if (descricao.getBytes(StandardCharsets.UTF_8).length > 65535) {
            throw new IllegalArgumentException("\nA descrição ultrapassa o tamanho máximo permitido!\n");
        }

        this.descricao = descricao;
    }

    // Metodo para alterar status do chamado. Exemplo ABERTO direto para RESOLVIDO,
    // não é permitido.
    // Antes precisa passar pelos outros status
    public void alterarStatus(Status novoStatus) {
        if (this.status == Status.ABERTO && novoStatus == Status.EM_ATENDIMENTO) {
            this.status = novoStatus; // Se o status atual(this.status) for ABERTO & novo status for EM ATENDIMENTO,
                                      // executa alteração do status
        } else if (this.status == Status.EM_ATENDIMENTO && novoStatus == Status.RESOLVIDO) {
            this.status = novoStatus;
        } else if (this.status == Status.RESOLVIDO && novoStatus == Status.ENCERRADO) {
            this.status = novoStatus;
        } else {
            // Se o novo status nao for valido, lança a mensagem de exceção
            throw new TransicaoStatusInvalidaException("\nTransição de status inválida!\n");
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
        if (titulo.codePointCount(0, titulo.length()) > 150) {
            throw new IllegalArgumentException("\nO título deve possuir no máximo 150 caracteres!\n");
        }
    }

    private void validarSolicitante(String solicitante) {

        if (solicitante == null || solicitante.isBlank()) {
            throw new IllegalArgumentException("\nNão é permitido o nome do solicitante em branco!\n");
        }
        if (solicitante.codePointCount(0, solicitante.length()) > 100) {
            throw new IllegalArgumentException("\nO solicitante deve possuir no máximo 100 caracteres!\n");
        }
    }
}