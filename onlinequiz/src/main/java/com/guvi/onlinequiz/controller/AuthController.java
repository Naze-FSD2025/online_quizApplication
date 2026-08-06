package com.guvi.onlinequiz.controller;
import io.swagger.v3.oas.annotations.Operation;
import com.guvi.onlinequiz.dto.LoginRequest;
import com.guvi.onlinequiz.dto.LoginResponse;
import com.guvi.onlinequiz.dto.RegisterRequest;
import com.guvi.onlinequiz.entity.User;
import com.guvi.onlinequiz.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService) {

        this.authService = authService;
    }
    @Operation(summary = "Register a new user")
    @PostMapping("/register")
    public User register(
            @Valid @RequestBody RegisterRequest request) {

        return authService.register(request);
    }


    @Operation(summary = "Login and generate JWT token")
    @PostMapping("/login")
    public User login(
            @Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}