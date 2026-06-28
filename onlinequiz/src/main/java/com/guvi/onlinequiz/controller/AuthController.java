package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.dto.LoginRequest;
import com.guvi.onlinequiz.dto.LoginResponse;
import com.guvi.onlinequiz.dto.RegisterRequest;
import com.guvi.onlinequiz.entity.User;
import com.guvi.onlinequiz.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/register")
    public User register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}