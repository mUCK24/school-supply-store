package com.payment.demo.dto;

import java.util.Map;

public class ErrorResponseDto {

    private int status;
    private String message;
    private Map<String, String> errors;

    public ErrorResponseDto(int status, String message, Map<String, String> errors) {
        this.status = status;
        this.message = message;
        this.errors = errors;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}
