package com.tasklist.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.tasklist.domain.dto.ErrorHandling;

@ControllerAdvice // vai lidar com as exceções dos controladores
public class GlobalExceptionHandler {

    // se bater com uma exception desse tipo, vai retornar a classe criada
    @ExceptionHandler({ IllegalArgumentException.class })
    public ResponseEntity<ErrorHandling> handleExceptions(RuntimeException ex, WebRequest request) {
        ErrorHandling handling = new ErrorHandling(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(handling, HttpStatus.BAD_REQUEST);
    }
}
