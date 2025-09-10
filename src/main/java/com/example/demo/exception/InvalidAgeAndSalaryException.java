package com.example.demo.exception;

/**
 * @author HONGFR
 * @date 9/10/2025 2:17 PM
 * @version 1.0
 */public class InvalidAgeAndSalaryException extends RuntimeException {
  public InvalidAgeAndSalaryException(String message) {
    super(message);
  }
}
