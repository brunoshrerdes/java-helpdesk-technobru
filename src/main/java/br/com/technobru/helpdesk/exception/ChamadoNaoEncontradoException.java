package br.com.technobru.helpdesk.exception;

public class ChamadoNaoEncontradoException
        extends IllegalArgumentException {

    public ChamadoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}