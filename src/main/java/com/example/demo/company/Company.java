package com.example.demo.company;

import com.example.demo.common.BaseEntity;
import com.example.demo.employee.Employee;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "COMPANIES")
public class Company extends BaseEntity {

    @Column(name = "NAME", nullable = false)
    private String name;
    @Column(name = "DESCRIPTION")
    private String description;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(final Employee employee) {
        employees.add(employee);
        employee.setCompany(this);
    }

    public void removeEmployee(final Employee employee) {
        employees.remove(employee);
        employee.setCompany(null);
    }
}
