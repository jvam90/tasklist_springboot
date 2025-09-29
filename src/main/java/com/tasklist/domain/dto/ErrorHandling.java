package com.tasklist.domain.dto;

public record ErrorHandling(
        int statusCode,
        String message,
        String details) {

}
