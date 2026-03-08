package com.example.demo.employee;

import com.example.demo.employee.request.EmployeeRequest;
import com.example.demo.employee.request.EmployeeUpdateRequest;
import com.example.demo.employee.response.EmployeeResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {
    EmployeeResponse create(EmployeeRequest request);
    EmployeeResponse find(Integer employeeId);
    List<EmployeeResponse> findAll(Pageable pageable);
    List<EmployeeResponse> findEmployeeByFirstName(String firstName, Pageable pageable);
    EmployeeResponse update(Integer employeeId, EmployeeUpdateRequest request);
    void delete(Integer employeeId);
}
