package com.example.springsql.common;

public class CreditApplicationNotFoundException extends RuntimeException {
    public CreditApplicationNotFoundException(Long id) {
        super("Credit application not found with id: " + id);
    }
}