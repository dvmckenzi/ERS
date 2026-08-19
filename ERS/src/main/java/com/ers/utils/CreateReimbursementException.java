package com.ers.utils;

public class CreateReimbursementException extends RuntimeException {
    public CreateReimbursementException(String message) {
        super(message);
    }
    public CreateReimbursementException(String message, Throwable cause) {
        super(message, cause);
    }
}
