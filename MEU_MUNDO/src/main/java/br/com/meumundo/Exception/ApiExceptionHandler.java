package br.com.meumundo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(RegraNegocioException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroApi tratarRegra(RegraNegocioException exception) {
        return new ErroApi(LocalDateTime.now(), 400, "Regra de negócio", exception.getMessage());
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroApi tratarNaoEncontrado(RecursoNaoEncontradoException exception) {
        return new ErroApi(LocalDateTime.now(), 404, "Recurso não encontrado", exception.getMessage());
    }

    @ExceptionHandler(ResponseStatusException.class)
    public org.springframework.http.ResponseEntity<ErroApi> tratarStatus(ResponseStatusException exception) {
        int status = exception.getStatusCode().value();
        return org.springframework.http.ResponseEntity.status(status)
                .body(new ErroApi(LocalDateTime.now(), status, "Erro na requisição", exception.getReason()));
    }
}
