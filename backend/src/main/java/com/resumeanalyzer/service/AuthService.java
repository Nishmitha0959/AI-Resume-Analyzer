package com.resumeanalyzer.service;

import com.resumeanalyzer.model.User;
import com.resumeanalyzer.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String register(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already exists!";
        }

        userRepository.save(user);
        return "Registration Successful";
    }

    public String login(String email, String password) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return "Invalid Email or Password";
        }

        User user = optionalUser.get();

        if (!user.getPassword().equals(password)) {
            return "Invalid Email or Password";
        }

        return "Login Successful";
    }
}