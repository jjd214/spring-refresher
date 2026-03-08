package com.example.demo.task;

import com.example.demo.common.BaseEntity;
import com.example.demo.employee.Employee;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "TASKS")
public class Task extends BaseEntity {

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "DESCRIPTION")
    private String description;

    @ManyToMany(mappedBy = "tasks")
    @JsonIgnoreProperties("tasks")
    private Set<Employee> employees = new HashSet<>();

    public void assignEmployee(final Employee employee) {
        employees.add(employee);
        employee.getTasks().add(this);
    }

    public void reassignEmployee(final Employee employee) {
        employees.remove(employee);
        employee.getTasks().remove(this);
    }
}
