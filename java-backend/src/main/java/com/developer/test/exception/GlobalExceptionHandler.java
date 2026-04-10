package com.developer.test.exception;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAllExceptions(Exception ex, HttpServletRequest request) {
        
        // Registra el método, la ruta y el mensaje de error exacto
        log.error("Error processing [HTTP {} {}]: {}", 
            request.getMethod(), 
            request.getRequestURI(), 
            ex.getMessage(), 
            ex // Pasamos la excepción completa para imprimir el StackTrace en consola
        );
        
        // Respondemos con un 500 generico al cliente para no filtrar código sensible
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("An internal error occurred.");
    }
}