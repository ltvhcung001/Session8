package org.example.session8.controllers;

import org.example.session8.dto.respone.ApiResponse;
import org.example.session8.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFoundException(ResourceNotFoundException e) {
        return new ResponseEntity<>(
                ApiResponse.<Object>builder()
                    .success(false)
                    .message(e.getMessage())
                    .build()
                ,HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        return new ResponseEntity<>(
                ApiResponse.<Object>builder()
                        .success(false)
                        .message("Số tồn kho không được âm!")
                        .build()
                , HttpStatus.BAD_REQUEST);
    }
}
