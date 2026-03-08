package com.example.demo.task.response;

import com.example.demo.employee.response.CompanySummary;
import com.example.demo.types.Gender;

import java.time.LocalDateTime;

public record EmployeeSummary(
        Integer id,
        String firstName,
        String lastName,
        Gender gender,
        Integer age,
        CompanySummary company,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
