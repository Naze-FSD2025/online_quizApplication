package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.entity.PasswordResetToken;
import com.guvi.onlinequiz.entity.User;
import com.guvi.onlinequiz.repository.PasswordResetTokenRepository;
import com.guvi.onlinequiz.repository.UserRepository;
import com.guvi.onlinequiz.service.EmailService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Controller
public class ForgotPasswordController {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public ForgotPasswordController(
            UserRepository userRepository,
            PasswordResetTokenRepository tokenRepository,
            EmailService emailService,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {

        return "forgot-password";
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(
            @RequestParam String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElse(null);

        if (user == null) {

            return "redirect:/login";
        }

        String token =
                UUID.randomUUID().toString();

        PasswordResetToken resetToken =
                new PasswordResetToken();

        resetToken.setToken(token);
        resetToken.setUser(user);

        resetToken.setExpiryDate(
                LocalDateTime.now().plusHours(1));

        tokenRepository.save(resetToken);

        String resetLink =
                "http://localhost:8080/reset-password?token="
                        + token;

        emailService.sendPasswordResetEmail(
                email,
                resetLink);

        return "redirect:/login";
    }

    @GetMapping("/reset-password")
    public String resetPasswordPage(
            @RequestParam String token,
            Model model) {

        model.addAttribute(
                "token",
                token);

        return "reset-password";
    }

    @PostMapping("/reset-password")
    public String resetPassword(
            @RequestParam String token,
            @RequestParam String password) {

        PasswordResetToken resetToken =
                tokenRepository.findByToken(token)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Invalid Token"));

        User user =
                resetToken.getUser();

        user.setPassword(
                passwordEncoder.encode(
                        password));

        userRepository.save(user);

        return "redirect:/login";
    }
}