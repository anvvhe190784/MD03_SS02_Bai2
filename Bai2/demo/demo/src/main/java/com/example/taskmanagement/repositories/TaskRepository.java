package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.Task;
import com.example.taskmanagement.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        // Define users to assign to tasks
        User admin = new User(1L, "john_doe", "john@example.com", "ADMIN");
        User user1 = new User(2L, "jane_smith", "jane@example.com", "USER");
        User user2 = new User(3L, "bob_johnson", "bob@example.com", "USER");

        // Hardcode at least 10 tasks
        tasks.add(new Task(1L, "Set up Spring Boot project", "Initialize project metadata and configurations", "HIGH", admin));
        tasks.add(new Task(2L, "Create Entity Classes", "Write Java classes for User and Task", "HIGH", user1));
        tasks.add(new Task(3L, "Create Repositories", "Implement UserRepository and TaskRepository with mocked data", "MEDIUM", user2));
        tasks.add(new Task(4L, "Create Services", "Implement UserService and TaskService", "MEDIUM", user1));
        tasks.add(new Task(5L, "Create Controllers", "Implement UserController and TaskController", "HIGH", admin));
        tasks.add(new Task(6L, "Configure Constructor DI", "Use @Autowired constructor-based injection", "HIGH", admin));
        tasks.add(new Task(7L, "Verify Beans initialization", "Ensure Spring container loads successfully", "MEDIUM", user2));
        tasks.add(new Task(8L, "Write Unit Tests", "Verify repository and service method behaviors", "LOW", user1));
        tasks.add(new Task(9L, "Perform Code Review", "Review package structure and clean code practices", "LOW", admin));
        tasks.add(new Task(10L, "Write Documentation", "Document endpoints and running instructions", "LOW", user2));
    }

    public List<Task> findAll() {
        return tasks;
    }
}
