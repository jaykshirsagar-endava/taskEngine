package com.jetbrains.marco;

import com.jetbrains.marco.configuration.AppConfig;
import com.jetbrains.marco.model.Employee;
import com.jetbrains.marco.model.Task;
import com.jetbrains.marco.service.AssignmentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Map;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        AssignmentService assignmentService = context.getBean(AssignmentService.class);
        Map<Task, Employee> assignments = assignmentService.createAssignments();

        assignments.forEach((task, employee) ->
                System.out.println(task.getName() + " -> " + employee.getName()));

    }
}
