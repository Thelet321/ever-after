package com.theeverafter.service;

import com.theeverafter.model.User;
import com.theeverafter.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Plain CRUD for User - real authentication/authorization is planned but not built yet.
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Saves a new user to the database.
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // Finds one user by id, or throws if it doesn't exist.
    public User getUserById(Long id) {
        Optional<User> result = userRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("User not found with id: " + id);
        }
        return result.get();
    }

    // Returns every user in the database.
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Updates only the fields that were actually provided, leaving the rest of the user untouched.
    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);
        if (updatedUser.getName() != null) {
            existingUser.setName(updatedUser.getName());
        }
        if (updatedUser.getEmail() != null) {
            existingUser.setEmail(updatedUser.getEmail());
        }
        if (updatedUser.getPassword() != null) {
            existingUser.setPassword(updatedUser.getPassword());
        }
        if (updatedUser.getRole() != null) {
            existingUser.setRole(updatedUser.getRole());
        }
        return userRepository.save(existingUser);
    }

    // Deletes a user by id.
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
