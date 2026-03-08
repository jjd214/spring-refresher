package com.example.demo.employee.response;

import com.example.demo.types.Gender;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public record EmployeeResponse(
        Integer id,
        String firstName,
        String lastName,
        Gender gender,
        Integer age,
        CompanySummary company,
        Set<TaskSummary> tasks,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
