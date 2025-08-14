package com.br.my_pet_stock.exception;

import com.br.my_pet_stock.domain.DTO.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ApiResponse<Object>> handlerNotFound(Exception ex, HttpServletRequest req) {
        ApiResponse<Object> body = new ApiResponse<>(
                null,
                false,
                new ApiErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        "Not Found",
                        ex.getMessage(),
                        req.getRequestURI()
                ),
                new ArrayList<String>()
        ) ;
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<Object>> handlerIllegalState(Exception ex, HttpServletRequest req) {
        ApiResponse<Object> body = new ApiResponse<>(
                null,
                false,
                new ApiErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        "Illegal State",
                        ex.getMessage(),
                        req.getRequestURI()
                ),
                new ArrayList<String>()
        ) ;
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handlerGeneric(Exception ex, HttpServletRequest req) {
        ApiResponse<Object> body = new ApiResponse<>(
                null,
                false,
                new ApiErrorResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        "Internal Server Error",
                        "Unexpected error",
                        req.getRequestURI()
                ),
                new ArrayList<String>()

        ) ;
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
