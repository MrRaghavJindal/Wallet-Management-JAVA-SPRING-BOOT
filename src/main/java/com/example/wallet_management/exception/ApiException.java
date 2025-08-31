package com.example.wallet_management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST) // default status, can override in handler
public class ApiException extends RuntimeException {
    public ApiException(String message) {
        super(message);
    }
}
