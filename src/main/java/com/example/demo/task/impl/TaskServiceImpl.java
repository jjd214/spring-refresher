package com.example.demo.task.impl;

import com.example.demo.employee.Employee;
import com.example.demo.employee.EmployeeRepository;
import com.example.demo.task.Task;
import com.example.demo.task.TaskMapper;
import com.example.demo.task.TaskRepository;
import com.example.demo.task.TaskService;
import com.example.demo.task.request.TaskRequest;
import com.example.demo.task.request.TaskUpdateRequest;
import com.example.demo.task.response.TaskResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final EmployeeRepository employeeRepository;

    @Transactional
    @Override
    public TaskResponse create(final TaskRequest request) {
        final var task = taskMapper.toEntity(request);
        final var savedTask = taskRepository.save(task);
        return taskMapper.toTaskResponse(savedTask);
    }

    @Transactional(readOnly = true)
    @Override
    public TaskResponse find(final Integer taskId) {
        return taskMapper.toTaskResponse(findTaskByIdOrThrow(taskId));
    }

    @Transactional(readOnly = true)
    @Override
    public List<TaskResponse> findAll(Pageable pageable) {
        return taskRepository
                .findAll(pageable)
                .stream()
                .map(taskMapper::toTaskResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<TaskResponse> findTaskByName(final String taskName, final Pageable pageable) {
        return taskRepository
                .findAllByNameContainsIgnoreCase(taskName, pageable)
                .stream()
                .map(taskMapper::toTaskResponse)
                .toList();
    }

    @Transactional
    @Override
    public TaskResponse update(final Integer taskId, final TaskUpdateRequest request) {
        final var task = findTaskByIdOrThrow(taskId);
        taskMapper.updateEntity(request, task);
        final var savedTask = taskRepository.save(task);
        return taskMapper.toTaskResponse(savedTask);
    }

    @Transactional
    @Override
    public void delete(final Integer taskId) {
        taskRepository.delete(findTaskByIdOrThrow(taskId));
    }

    @Transactional
    @Override
    public TaskResponse assignEmployee(final Integer taskId, final Integer employeeId) {
        final var task = findTaskByIdOrThrow(taskId);
        final var employee = findEmployeeByIdOrThrow(employeeId);
        task.assignEmployee(employee);
        final var savedTask = taskRepository.save(task);
        return taskMapper.toTaskResponse(savedTask);
    }

    @Transactional
    @Override
    public void reassignEmployee(final Integer taskId, final Integer employeeId) {
        final var task = findTaskByIdOrThrow(taskId);
        final var employee = findEmployeeByIdOrThrow(employeeId);
        task.reassignEmployee(employee);
        taskRepository.save(task);
    }

    private Task findTaskByIdOrThrow(final Integer taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(()-> new EntityNotFoundException("Task not found by id " + taskId));
    }

    private Employee findEmployeeByIdOrThrow(final Integer employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(()-> new EntityNotFoundException("Employee not found by id " + employeeId));
    }
}
