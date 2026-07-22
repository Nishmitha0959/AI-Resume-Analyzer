package com.resumeanalyzer.service;

import com.resumeanalyzer.model.User;
import com.resumeanalyzer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register a new user
    public String register(User user) {

        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            return "Email already registered!";
        }

        userRepository.save(user);

        return "Registration Successful!";
    }

    // Login
    public String login(String email, String password) {

        Optional<User> user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            return "User not found!";
        }

        if (!user.get().getPassword().equals(password)) {
            return "Invalid Password!";
        }

        return "Login Successful!";
    }
}