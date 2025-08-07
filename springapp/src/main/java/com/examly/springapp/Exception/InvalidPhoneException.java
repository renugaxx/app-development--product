package com.examly.springapp.Exception;

public class InvalidPhoneException extends RuntimeException {
    
    public InvalidPhoneException() {
        super("Invalid phone number provided.");
    }

    public InvalidPhoneException(String message) {
        super(message);
    }
}
