package com.example.springsql.database;

public record DatabaseConnectionHoldResponse(
        String message,
        long durationMs,
        String connectionDescription,
        DatabasePoolStatus poolStatusWhileHeld) {
}
