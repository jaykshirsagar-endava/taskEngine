package com.jetbrains.marco.service;

import com.jetbrains.marco.model.Employee;
import com.jetbrains.marco.model.Task;
import com.jetbrains.marco.repository.EmployeeRepository;
import com.jetbrains.marco.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AssignmentService implements SimpleAssignmentStrategy {

    private final EmployeeRepository employeeRepository;
    private final TaskRepository taskRepository;

    public AssignmentService(EmployeeRepository employeeRepository, TaskRepository taskRepository) {
        this.employeeRepository = employeeRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    public Map<Task, Employee> createAssignments() {
        List<Employee> employees = employeeRepository.getEmployees();
        List<Task> tasks = taskRepository.getTasks();

        Map<String, Employee> skillToEmployee = new HashMap<>();
        for (Employee employee : employees) {
            if (employee.getSkills() == null) continue;
            for (String skill : employee.getSkills()) {
                skillToEmployee.putIfAbsent(skill, employee);
            }
        }

        Map<Task, Employee> assignment = new HashMap<>();
        for (Task task : tasks) {
            Employee match = skillToEmployee.get(task.getSkill());
            if (match != null) {
                assignment.put(task, match);
            }
        }

        return assignment;
    }

    public void printAssignments() {
        Map<Task, Employee> assignments = createAssignments();
        assignments.forEach((task, employee) ->
                System.out.println(task.getName() + " -> " + employee.getName()));
    }
}
