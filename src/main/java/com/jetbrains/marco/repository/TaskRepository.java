package com.jetbrains.marco.repository;

import com.jetbrains.marco.model.Task;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskRepository {
    List<Task> tasks = List.of(
            new Task("Implement login", "Java"),
            new Task("Data migration", "JavaScript"),
            new Task("Build API client", "Python")
    );

    public List<Task> getTasks() {
        return tasks;
    }
}
