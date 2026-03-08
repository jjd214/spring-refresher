package com.example.demo.task;

import com.example.demo.task.request.TaskRequest;
import com.example.demo.task.request.TaskUpdateRequest;
import com.example.demo.task.response.TaskResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TaskService {
    TaskResponse create(TaskRequest request);
    TaskResponse find(Integer taskId);
    List<TaskResponse> findAll(Pageable pageable);
    List<TaskResponse> findTaskByName(String taskName, Pageable pageable);
    TaskResponse update(Integer taskId, TaskUpdateRequest request);
    void delete(Integer taskId);
    TaskResponse assignEmployee(Integer taskId, Integer employeeId);
    void reassignEmployee(Integer taskId, Integer employeeId);
}
