package com.example.voltguard.dto;

import java.time.LocalDateTime;

public record ApiErrorResponseDto(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path) {
}
