package com.LP2.Aventura_Solo.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({PersonagemInexistenteException.class, ItemNaoEncontradoException.class})
    public ResponseEntity<Map<String, String>> tratarNaoEncontrado(Exception e) {
        return resposta(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler({EnergiaInsuficienteException.class, MissaoIndisponivelException.class, CenarioIndisponivelException.class,
            AventuraFinalizadaException.class})
    public ResponseEntity<Map<String, String>> tratarConflito(Exception e) {
        return resposta(HttpStatus.CONFLICT, e);
    }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ResponseEntity<Map<String, String>> tratarRequisicaoInvalida(Exception e) {
        return resposta(HttpStatus.BAD_REQUEST, e);
    }

    private ResponseEntity<Map<String, String>> resposta(HttpStatus status, Exception e) {
        return ResponseEntity.status(status).body(Map.of("erro", e.getMessage()));
    }
}