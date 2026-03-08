package com.example.demo.task.response;

import java.time.LocalDateTime;
import java.util.List;

public record TaskResponse(
    Integer id,
    String name,
    String description,
    List<EmployeeSummary> employees,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}
