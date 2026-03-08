package com.example.demo.employee.impl;

import com.example.demo.company.Company;
import com.example.demo.company.CompanyRepository;
import com.example.demo.employee.*;
import com.example.demo.employee.request.EmployeeRequest;
import com.example.demo.employee.request.EmployeeUpdateRequest;
import com.example.demo.employee.response.EmployeeResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final CompanyRepository companyRepository;

    @Transactional
    @Override
    public EmployeeResponse create(final EmployeeRequest request) {
        Company company = null;
        if (request.companyId() != null) {
            company = findCompanyByIdOrThrow(request.companyId());
        }
        final var employee = employeeMapper.toEntity(request, company);
        final var savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toEmployeeResponse(savedEmployee);
    }

    @Transactional(readOnly = true)
    @Override
    public EmployeeResponse find(final Integer employeeId) {
        return employeeMapper.toEmployeeResponse(findEmployeeByIdOrThrow(employeeId));
    }

    @Transactional(readOnly = true)
    @Override
    public List<EmployeeResponse> findAll(Pageable pageable) {
        return employeeRepository
                .findAll(pageable)
                .stream()
                .map(employeeMapper::toEmployeeResponse)
                .toList();

    }

    @Transactional(readOnly = true)
    @Override
    public List<EmployeeResponse> findEmployeeByFirstName(final String firstName, Pageable pageable) {
        return employeeRepository
                .findAllByFirstNameContainsIgnoreCase(firstName, pageable)
                .stream()
                .map(employeeMapper::toEmployeeResponse)
                .toList();
    }

    @Transactional
    @Override
    public EmployeeResponse update(final Integer employeeId, final EmployeeUpdateRequest request) {
        final var employee = findEmployeeByIdOrThrow(employeeId);
        employeeMapper.updateEntity(request, employee);

        if (request.companyId() != null) {
            final var newCompany = findCompanyByIdOrThrow(request.companyId());
            employee.changeCompany(newCompany);
        }

        final var savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toEmployeeResponse(savedEmployee);
    }

    @Transactional(readOnly = true)
    @Override
    public void delete(final Integer employeeId) {
        employeeRepository.delete(findEmployeeByIdOrThrow(employeeId));
    }

    private Employee findEmployeeByIdOrThrow(final Integer employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(()-> new EntityNotFoundException("Employee not found by id " + employeeId));
    }

    private Company findCompanyByIdOrThrow(final Integer companyId) {
        return companyRepository.findById(companyId)
                .orElseThrow(()-> new EntityNotFoundException("Company id not found by companyId: " + companyId));
    }
}
