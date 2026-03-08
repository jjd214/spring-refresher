package com.example.demo.employee.response;

import java.time.LocalDateTime;

public record TaskSummary(
        String name,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
