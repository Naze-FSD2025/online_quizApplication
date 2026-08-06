package com.guvi.onlinequiz.controller;

import jakarta.servlet.http.HttpSession;
import com.guvi.onlinequiz.entity.User;
import com.guvi.onlinequiz.repository.UserRepository;
import com.guvi.onlinequiz.service.EmailService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthPageController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public AuthPageController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            EmailService emailService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @GetMapping("/register")
    public String registerPage() {

        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password) {

        User user = new User();

        user.setUsername(username);
        user.setEmail(email);

        user.setPassword(
                passwordEncoder.encode(password));

        user.setRole("USER");

        userRepository.save(user);

        try {

            emailService.sendRegistrationEmail(
                    email,
                    username);

        } catch (Exception e) {

            e.printStackTrace();
        }

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {

        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        User user = userRepository
                .findByEmail(email)
                .orElse(null);

        if (user == null) {

            return "redirect:/login?error";
        }

        if (!passwordEncoder.matches(
                password,
                user.getPassword())) {

            return "redirect:/login?error";
        }

        session.setAttribute(
                "loggedInUser",
                user);

        if ("ADMIN".equals(user.getRole())) {

            return "redirect:/admin/dashboard";
        }

        return "redirect:/user/dashboard";
    }

    @GetMapping("/logout")
    public String logout(
            HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}