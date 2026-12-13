package com.eventia.web.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
        int status,
        String error,
        String message,
        Map<String, String> fields,
        LocalDateTime timestamp
) {
}
