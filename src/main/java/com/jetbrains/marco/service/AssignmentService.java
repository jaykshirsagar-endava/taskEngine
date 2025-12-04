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

    /*
        Razvan: 
        1. The logic is correct but a bit inefficient.
        I would first iterate through all the tasks (second 'for' here) because we are interested in assigning all tasks, then, within the 'for' iterate through the Employees
        and see if current employee's list of skills contains the current required task's skill...if yes, add the pair in the final map and go to the next task...

        2. From design point of view, you should call this 'business' service method in the main App, then the printing part could be directly in the App's main()...
    */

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
