package com.bookmyshow.movieservice.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class GlobalExceptionHandler {
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<Map<String, String>> handleApi(ApiException ex){
        return  ResponseEntity.status(ex.getHttpStatus()).body(Map.of("error", ex.getMessage()) );
    }
}
