package com.online.ecom.exception;
public class DuplicateSkuCodeException extends RuntimeException {
    public DuplicateSkuCodeException(String message) {
        super(message);
    }
}