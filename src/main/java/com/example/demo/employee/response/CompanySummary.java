package com.example.demo.employee.response;

import java.time.LocalDateTime;

public record CompanySummary(
        Integer id,
        String name,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
