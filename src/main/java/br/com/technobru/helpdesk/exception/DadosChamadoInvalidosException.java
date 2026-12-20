package br.com.technobru.helpdesk.exception;
import br.com.technobru.helpdesk.exception.DadosChamadoInvalidosException;

public class DadosChamadoInvalidosException
        extends IllegalArgumentException {

    public DadosChamadoInvalidosException(String mensagem) {
        super(mensagem);
    }
}