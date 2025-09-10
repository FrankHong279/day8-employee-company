package com.example.demo.exception;

/**
 * @author HONGFR
 * @version 1.0
 * @date 9/10/2025 3:18 PM
 */
public class InvalidStatusException extends RuntimeException {
    public InvalidStatusException(String message) {
        super(message);
    }
}
