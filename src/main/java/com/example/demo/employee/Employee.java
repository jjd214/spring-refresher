package com.example.demo.employee;

import com.example.demo.common.BaseEntity;
import com.example.demo.company.Company;
import com.example.demo.task.Task;
import com.example.demo.types.Gender;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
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
@Table(name = "EMPLOYEES")
@Entity
public class Employee extends BaseEntity {

    @Column(name = "FIRST_NAME", length = 100)
    private String firstName;

    @Column(name = "LAST_NAME", length = 100)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "GENDER")
    private Gender gender;

    @Column(name = "AGE")
    private Integer age;

    @ManyToOne
    @JoinColumn(name = "COMPANY_ID")
    private Company company;

    @ManyToMany
    @JoinTable(
            name = "EMPLOYEE_TASK",
            joinColumns = @JoinColumn(name = "EMPLOYEE_ID"),
            inverseJoinColumns = @JoinColumn(name = "TASK_ID")
    )
    @JsonIgnoreProperties("employees")
    private Set<Task> tasks = new HashSet<>();

    public void changeCompany(final Company newCompany) {
        if (company != null) {
            company.removeEmployee(this);
        }
        if (newCompany != null) {
            newCompany.addEmployee(this);
        }
    }
}
