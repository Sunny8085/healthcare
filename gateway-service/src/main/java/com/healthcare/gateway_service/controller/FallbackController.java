package com.healthcare.gateway_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fallback")
public class FallbackController {
	
	@RequestMapping("/{serviceName}") // Handles GET, POST, PUT, DELETE, etc.
    public ResponseEntity<Map<String, Object>> fallback(@PathVariable String serviceName, HttpMethod method) {
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("status", false);
        responseBody.put("message", "Service '" + serviceName + "' is currently unavailable. Please try again later.");
        responseBody.put("requestedService", serviceName);
        responseBody.put("originalRequestMethod", method.toString());
        responseBody.put("timestamp", java.time.Instant.now().toString());

        return ResponseEntity
                .status(503) // Service Unavailable
                .body(responseBody);
    }
	
}
