package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @SuppressWarnings("unused")
    @ExceptionHandler(VeiculoNaoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> handleVeiculoNaoEncontrado(VeiculoNaoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildErro(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
    }

    @SuppressWarnings("unused")
    @ExceptionHandler(RendaInsuficienteException.class)
    public ResponseEntity<Map<String, Object>> handleRendaInsuficiente(RendaInsuficienteException ex) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
                .body(buildErro(HttpStatus.UNPROCESSABLE_CONTENT.value(), ex.getMessage()));
    }

    @SuppressWarnings("unused")
    @ExceptionHandler(DataInvalidaException.class)
    public ResponseEntity<Map<String, Object>> handleDataInvalida(DataInvalidaException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildErro(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }

    @SuppressWarnings("unused")
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidacao(MethodArgumentNotValidException ex) {
        String mensagem = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildErro(HttpStatus.BAD_REQUEST.value(), mensagem));
    }

    private Map<String, Object> buildErro(int status, String mensagem) {
        return Map.of(
                "status", status,
                "mensagem", mensagem,
                "timestamp", LocalDateTime.now().toString()
        );
    }
}
