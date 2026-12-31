package dev.gabriel.sistemabancario.infrastructure.rest;

import dev.gabriel.sistemabancario.application.exception.AccountNotFoundException;
import dev.gabriel.sistemabancario.domain.exception.DomainException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity handleNotFound(AccountNotFoundException ex){
        return ResponseEntity.status(NOT_FOUND).body(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", NOT_FOUND.value(),
                "error", "Not Found",
                "message", ex.getMessage()
        ));
    }

    @ExceptionHandler(DomainException.class)
    public ResponseEntity handleDomainExeption(DomainException ex){
        return ResponseEntity.status(BAD_REQUEST).body(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", BAD_REQUEST.value(),
                "error", "Bad Request",
                "message", ex.getMessage()
        ));
    }
}
