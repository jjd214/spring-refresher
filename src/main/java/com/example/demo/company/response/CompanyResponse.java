package com.example.demo.company.response;

import java.time.LocalDateTime;

public record CompanyResponse(
        String name,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
