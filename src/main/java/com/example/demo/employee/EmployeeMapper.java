package com.example.demo.employee;

import com.example.demo.company.Company;
import com.example.demo.employee.request.EmployeeRequest;
import com.example.demo.employee.request.EmployeeUpdateRequest;
import com.example.demo.employee.response.CompanySummary;
import com.example.demo.employee.response.EmployeeResponse;
import com.example.demo.employee.response.TaskSummary;
import com.example.demo.task.Task;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class EmployeeMapper {

    public Employee toEntity(final EmployeeRequest request, final Company company) {
        return Employee
                .builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .gender(request.gender())
                .age(request.age())
                .company(company)
                .build();
    }

    public void updateEntity(final EmployeeUpdateRequest request, final Employee employee) {
        if (request.firstName() != null) employee.setFirstName(request.firstName());
        if (request.lastName() != null) employee.setLastName(request.lastName());
        if (request.gender() != null) employee.setGender(request.gender());
        if (request.age() != null) employee.setAge(request.age());
    }

    public EmployeeResponse toEmployeeResponse(final Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getGender(),
                employee.getAge(),
                employee.getCompany() != null ? toCompanySummary(employee.getCompany()) : null,
                employee.getTasks() != null ?
                        employee.getTasks()
                                .stream()
                                .map(this::toTaskSummary)
                                .collect(Collectors.toSet())
                        : null,
                employee.getCreated_at(),
                employee.getUpdated_at()
        );
    }

    private CompanySummary toCompanySummary(final Company company) {
        return new CompanySummary(
                company.getId(),
                company.getName(),
                company.getDescription(),
                company.getCreated_at(),
                company.getUpdated_at()
        );
    }

    private TaskSummary toTaskSummary(final Task task) {
        return new TaskSummary(
                task.getName(),
                task.getDescription(),
                task.getCreated_at(),
                task.getUpdated_at()
        );
    }
}
