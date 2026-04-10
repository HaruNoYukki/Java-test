package com.developer.test.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    // Inicializamos el Logger
    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Capturamos el tiempo exacto de inicio
        long startTime = System.currentTimeMillis();

        try {
            // Dejamos que la petición siga su curso (hacia tu TaskController)
            filterChain.doFilter(request, response);
        } finally {
            // 2. Calculamos la duración total justo antes de devolver la respuesta
            long duration = System.currentTimeMillis() - startTime;
            
            // 3. Obtenemos el status code
            int status = response.getStatus();
            
            // 4. Formateamos el log para que sea legible y consistente
            // Ejemplo de salida: INFO - HTTP GET /api/tasks - Status: 200 - 15ms
            log.info("HTTP {} {} - Status: {} - {}ms", 
                request.getMethod(), 
                request.getRequestURI(), 
                status, 
                duration);
        }
    }
}