package com.example.demo.exception;

/**
 * @author HONGFR
 * @version 1.0
 * @date 9/10/2025 1:45 PM
 */
public class InvalidAgeEmployeeException extends RuntimeException {
    public InvalidAgeEmployeeException(String message) {
        super(message);
    }
}
