package com.bookmyshow.userservice.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ApiException extends RuntimeException{
    private final HttpStatus httpStatus;

    public ApiException(HttpStatus httpStatus, String message){
        super(message);
        this.httpStatus=httpStatus;
    }
}
