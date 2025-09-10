package com.example.demo.exception;

/**
 * @author HONGFR
 * @version 1.0
 * @date 9/10/2025 6:59 PM
 */
public class InvalidCompanyIdException extends RuntimeException {
    public InvalidCompanyIdException(String message) {
        super(message);
    }
}
