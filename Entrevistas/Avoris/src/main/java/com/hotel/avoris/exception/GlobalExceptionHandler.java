package com.hotel.avoris.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.reactive.result.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(value = {InvalidDateFormatException.class})
    protected ResponseEntity<Object> errorHandlerFor400(Exception ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(value = {NoSuchSearchException.class})
    protected ResponseEntity<Object> errorHandlerFor204() {
        return ResponseEntity.noContent().build();
    }
}