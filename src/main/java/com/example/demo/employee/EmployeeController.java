package com.example.demo.employee;

import com.example.demo.employee.request.EmployeeRequest;
import com.example.demo.employee.request.EmployeeUpdateRequest;
import com.example.demo.employee.response.EmployeeResponse;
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
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody final EmployeeRequest request) {
        final var response = employeeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{employee-id}")
    public ResponseEntity<EmployeeResponse> find(@PathVariable("employee-id") final Integer employeeId) {
        final var response = employeeService.find(employeeId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> findAll(@PageableDefault(sort = "id") Pageable pageable) {
        final var response = employeeService.findAll(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponse>> findEmployeeByFirstName(
            @PageableDefault(sort = "id") Pageable pageable,
            @RequestParam(name = "firstName") final String firstName) {
        final var response = employeeService.findEmployeeByFirstName(firstName, pageable);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{employee-id}")
    public ResponseEntity<EmployeeResponse> update(
            @PathVariable("employee-id") final Integer employeeId,
            @Valid @RequestBody final EmployeeUpdateRequest request) {
        final var response = employeeService.update(employeeId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{employee-id}")
    public ResponseEntity<Void> delete(@PathVariable("employee-id") final Integer employeeId) {
        employeeService.delete(employeeId);
        return ResponseEntity.noContent().build();
    }
}
