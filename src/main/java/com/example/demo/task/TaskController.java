package com.example.demo.task;

import com.example.demo.task.request.TaskRequest;
import com.example.demo.task.request.TaskUpdateRequest;
import com.example.demo.task.response.TaskResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody final TaskRequest request) {
        final var response = taskService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{task-id}")
    public ResponseEntity<TaskResponse> find(@PathVariable("task-id") final Integer taskId) {
        final var response = taskService.find(taskId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> findAll(@PageableDefault(sort = "id") Pageable pageable) {
        final var response = taskService.findAll(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<TaskResponse>> findTaskByName(
            @RequestParam(name = "taskName") final String taskName,
            @PageableDefault(sort = "id") Pageable pageable) {
        final var response = taskService.findTaskByName(taskName, pageable);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{task-id}")
    public ResponseEntity<TaskResponse> update(
            @PathVariable("task-id") final Integer taskId,
            @Valid @RequestBody final TaskUpdateRequest request) {
        final var response = taskService.update(taskId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{task-id}")
    public ResponseEntity<Void> delete(@PathVariable("task-id") final Integer taskId) {
        taskService.delete(taskId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{task-id}/employees/{employee-id}")
    public ResponseEntity<TaskResponse> assignEmployee(
            @PathVariable("task-id") final Integer taskId,
            @PathVariable("employee-id") final Integer employeeId ) {
        final var response = taskService.assignEmployee(taskId, employeeId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{task-id}/employees/{employee-id}")
    public ResponseEntity<Void> reassignEmployee(
            @PathVariable("task-id") final Integer taskId,
            @PathVariable("employee-id") final Integer employeeId) {
        taskService.reassignEmployee(taskId, employeeId);
        return ResponseEntity.noContent().build();
    }
}
