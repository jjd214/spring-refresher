package com.example.demo.task;

import com.example.demo.company.Company;
import com.example.demo.employee.Employee;
import com.example.demo.employee.response.CompanySummary;
import com.example.demo.task.request.TaskRequest;
import com.example.demo.task.request.TaskUpdateRequest;
import com.example.demo.task.response.EmployeeSummary;
import com.example.demo.task.response.TaskResponse;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task toEntity(final TaskRequest request) {
        return Task
                .builder()
                .name(request.name())
                .description(request.description())
                .build();
    }

    public void updateEntity(final TaskUpdateRequest request, final Task task) {
        if (request.name() != null) task.setName(request.name());
        if (request.description() != null) task.setDescription(request.description());
    }

    public TaskResponse toTaskResponse(final Task task) {
        return new TaskResponse(
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getEmployees() != null ?
                        task.getEmployees()
                                .stream()
                                .map(this::toEmployeeSummary)
                                .toList()
                        : null,
                task.getCreated_at(),
                task.getUpdated_at()
        );
    }

    private EmployeeSummary toEmployeeSummary(final Employee employee) {
        return new EmployeeSummary(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getGender(),
                employee.getAge(),
                employee.getCompany() != null ? toCompanySummary(employee.getCompany()) : null,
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
}
