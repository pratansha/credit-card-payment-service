package com.marvel.payment.exception;

import com.marvel.payment.dto.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(Exception ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse("Invalid input"));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(RuntimeException ex) {
        if ("Payment not found".equals(ex.getMessage())) {
            return ResponseEntity.status(404).body(new ErrorResponse(ex.getMessage()));
        }
        return ResponseEntity.status(500).body(new ErrorResponse("Internal server error"));
    }
}