package com.example.demo.employee.request;

import com.example.demo.types.Gender;

public record EmployeeUpdateRequest(
        String firstName,
        String lastName,
        Gender gender,
        Integer age,
        Integer companyId
) {
}
