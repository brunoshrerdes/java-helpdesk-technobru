package br.com.technobru.helpdesk.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(SQLException.class)
    public ProblemDetail tratarErroBancoDados(SQLException e) {

        logger.error("Erro ao acessar o banco de dados", e);

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Não foi possível realizar a operação.");

        problema.setTitle("Erro interno do servidor");

        return problema;
    }

    @ExceptionHandler(ChamadoNaoEncontradoException.class)
    public ProblemDetail tratarChamadoNaoEncontrado(
            ChamadoNaoEncontradoException e) {

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                e.getMessage());

        problema.setTitle("Chamado não encontrado");

        return problema;
    }

    @ExceptionHandler(TransicaoStatusInvalidaException.class)
    public ProblemDetail tratarTransicaoInvalida(
            TransicaoStatusInvalidaException e) {

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                e.getMessage().trim());

        problema.setTitle("Transição de status inválida");

        return problema;
    }

    @ExceptionHandler(DadosChamadoInvalidosException.class)
    public ProblemDetail tratarDadosInvalidos(
            DadosChamadoInvalidosException e) {

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                e.getMessage().trim());

        problema.setTitle("Dados do chamado inválidos");

        return problema;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail tratarJsonInvalido(
            HttpMessageNotReadableException e) {

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Verifique os campos e os valores enviados na requisição.");

        problema.setTitle("Corpo da requisição inválido");

        return problema;
    }
}