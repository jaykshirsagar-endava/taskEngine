package com.jetbrains.marco.repository;

import com.jetbrains.marco.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {
    List<Employee> employees = List.of(
            new Employee("Alice", List.of("Java", "Spring")),
            new Employee("Bob", List.of("Python", "Django")),
            new Employee("Charlie", List.of("JavaScript", "React"))
    );

    public List<Employee> getEmployees() {
        return employees;
    }
}
