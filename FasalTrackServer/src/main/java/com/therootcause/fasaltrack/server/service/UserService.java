package com.therootcause.fasaltrack.server.service;

import com.therootcause.fasaltrack.server.entity.User;
import com.therootcause.fasaltrack.server.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for User operations.
 * Keeps business logic separate from controller.
 */
@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    /**
     * Create or update a user.
     */
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    /**
     * Fetch a user by ID or throw exception if not found.
     */
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id " + id));
    }

    /**
     * Fetch all users.
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Delete a user by ID.
     */
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException("User not found with id " + id);
        }
        userRepository.deleteById(id);
    }
}
