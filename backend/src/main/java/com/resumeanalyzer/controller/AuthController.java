package com.resumeanalyzer.controller;

import com.resumeanalyzer.model.User;
import com.resumeanalyzer.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {

        return authService.register(user);

    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> request) {

        return authService.login(
                request.get("email"),
                request.get("password")
        );
    }
}