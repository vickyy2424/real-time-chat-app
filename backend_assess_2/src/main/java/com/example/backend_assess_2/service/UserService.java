package com.example.backend_assess_2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend_assess_2.entity.User;
import com.example.backend_assess_2.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User updateUser(Long id, User updatedUser) {

        User existingUser =
                userRepository.findById(id).orElse(null);

        if (existingUser != null) {

            existingUser.setFullName(
                    updatedUser.getFullName()
            );

            existingUser.setEmail(
                    updatedUser.getEmail()
            );

            existingUser.setPassword(
                    updatedUser.getPassword()
            );

            existingUser.setStatus(
                    updatedUser.getStatus()
            );

            return userRepository.save(existingUser);
        }

        return null;
    }
    public String deleteUser(Long id) {

        userRepository.deleteById(id);

        return "User Deleted Successfully";
    }
}