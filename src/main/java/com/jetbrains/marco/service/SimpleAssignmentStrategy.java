package com.jetbrains.marco.service;


import com.jetbrains.marco.model.Employee;
import com.jetbrains.marco.model.Task;

import java.util.Map;

public interface SimpleAssignmentStrategy {
    public Map<Task, Employee> createAssignments();
}
