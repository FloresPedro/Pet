package com.example.demo.exception;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final ObjectMapper objectMapper;

    public GlobalExceptionHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<Map<String, Object>> handleExternalApiErrors(HttpClientErrorException ex) {
        try {
            String bodyErrorString = ex.getResponseBodyAsString();
            @SuppressWarnings("unchecked")
            Map<String, Object> errorJson = objectMapper.readValue(bodyErrorString, Map.class);
            return ResponseEntity.status(ex.getStatusCode()).body(errorJson);
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(ex.getStatusCode())
                    .body(Map.of("message", "Error en API Externa: " + ex.getMessage()));
        }
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String,Object>> handleBadRequest(ResponseStatusException ex){
        Map<String, Object> errorJson = new HashMap<>();
        errorJson.put("mesagge", ex.getMessage());
        errorJson.put("status", ex.getStatusCode());
        errorJson.put("code", "0505");
        return ResponseEntity.status(ex.getStatusCode()).body(errorJson);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleAnyError(Exception ex){
        Map<String, Object> errorJson = new HashMap<>();
        errorJson.put("mesagge", ex.getMessage());
        errorJson.put("status", ex.getCause());
        errorJson.put("code", "0505");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorJson);
    }
}
