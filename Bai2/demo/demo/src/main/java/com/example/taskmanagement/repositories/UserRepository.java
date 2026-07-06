package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        // Hardcode at least 3 users
        users.add(new User(1L, "john_doe", "john@example.com", "ADMIN"));
        users.add(new User(2L, "jane_smith", "jane@example.com", "USER"));
        users.add(new User(3L, "bob_johnson", "bob@example.com", "USER"));
    }

    public List<User> findAll() {
        return users;
    }
}
