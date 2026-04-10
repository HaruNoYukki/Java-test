package com.developer.test.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
@CrossOrigin(origins = "*")
public class HealthController {
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> status = new HashMap<>();
        status.put("service", "Java Backend");
        status.put("status", "UP");
        status.put("memory_free_mb", Runtime.getRuntime().freeMemory() / (1024 * 1024));
        status.put("memory_total_mb", Runtime.getRuntime().totalMemory() / (1024 * 1024));
        status.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(status);
    }
}
