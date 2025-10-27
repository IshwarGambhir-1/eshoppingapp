package com.yash.shoppingapp.exception;

/**
 * Not found runtime exception.
 */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
