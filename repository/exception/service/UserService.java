package com.example.usermanagement.service;

import com.example.usermanagement.entity.User;
import com.example.usermanagement.repository.UserRepository;
import com.example.usermanagement.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User createUser(User user) {
        if (repository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException(
                "Email already exists"
            );
        }
        return repository.save(user);
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User getUserById(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "User not found: " + id
                )
            );
    }

    public User updateUser(Long id, User details) {
        User user = getUserById(id);

        if (!user.getEmail().equals(details.getEmail())
                && repository.existsByEmail(details.getEmail())) {
            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        user.setName(details.getName());
        user.setEmail(details.getEmail());
        user.setRole(details.getRole());

        return repository.save(user);
    }

    public void deleteUser(Long id) {
        User user = getUserById(id);
        repository.delete(user);
    }
}
