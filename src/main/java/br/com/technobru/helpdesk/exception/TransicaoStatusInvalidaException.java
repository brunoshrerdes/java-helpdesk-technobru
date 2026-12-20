package br.com.technobru.helpdesk.exception;

public class TransicaoStatusInvalidaException
        extends IllegalArgumentException {

    public TransicaoStatusInvalidaException(String mensagem) {
        super(mensagem);
    }
}