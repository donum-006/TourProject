package com.example.TourProject.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // exception handler for the destination not found exception
    @ExceptionHandler(DestinationNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handlerNotFound(DestinationNotFoundException e) {
        return buildErrorResponse(HttpStatus.NOT_FOUND,e.getMessage());
    }
    // exception handler for Illegal arguments
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> handlerIllegalArguments(IllegalArgumentException e) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST,e.getMessage());
    }

    // exception handler for Validation failed at controller
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handlerMethodArgumentNotValid(MethodArgumentNotValidException e) {
        String message = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .reduce((a,b) -> a + "; " + b)
                .orElse("Validation Failed");
        return buildErrorResponse(HttpStatus.BAD_REQUEST,message);
    }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String,Object>> handleResponseStatus(ResponseStatusException e) {
        HttpStatus status = HttpStatus.valueOf(e.getStatusCode().value());
        return buildErrorResponse(status, e.getReason());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String,Object>> handleUnreadableBody(HttpMessageNotReadableException e) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Malformed JSON request body");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,Object>> handleDataIntegrity(DataIntegrityViolationException e) {
        return buildErrorResponse(HttpStatus.CONFLICT, "Database constraint violation");
    }
    // helper method
    private ResponseEntity<Map<String,Object>> buildErrorResponse(
            HttpStatus status, String message) {
        Map<String,Object> body = new LinkedHashMap<>();
        body.put("timestamp" ,Instant.now().toString());
        body.put("status",status.value());
        body.put("error",status.getReasonPhrase());
        body.put("message", message != null ? message : "Unexpected Error");
        return ResponseEntity.status(status).body(body);

    }

}