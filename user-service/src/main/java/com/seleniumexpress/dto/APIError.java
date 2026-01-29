package com.seleniumexpress.dto;

import java.time.LocalDateTime;

public record APIError(
        LocalDateTime time,
        int status,
        String message,
        String errorMessage,
        String path
) {
}
