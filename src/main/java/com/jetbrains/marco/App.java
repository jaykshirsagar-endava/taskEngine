package com.jetbrains.marco;

import com.jetbrains.marco.configuration.AppConfig;
import com.jetbrains.marco.service.AssignmentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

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
        assignmentService.printAssignments();

    }
}
