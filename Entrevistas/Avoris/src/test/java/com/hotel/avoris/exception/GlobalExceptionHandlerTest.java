package com.hotel.avoris.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {
    
    private final GlobalExceptionHandler globalExceptionHandler = new GlobalExceptionHandler();

    @Test
    void testErrorHandlerFor404() {
        ResponseEntity<Object> response = globalExceptionHandler.errorHandlerFor400(new InvalidDateFormatException("This is an error"));

        assertEquals(HttpStatusCode.valueOf(400), response.getStatusCode());
        assertEquals("This is an error", response.getBody());
    }

    @Test
    void testErrorHandlerFor204() {
        ResponseEntity<Object> response = globalExceptionHandler.errorHandlerFor204();

        assertEquals(HttpStatusCode.valueOf(204), response.getStatusCode());
    }

}