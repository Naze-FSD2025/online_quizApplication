package com.guvi.onlinequiz.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "login";
    }

//    @GetMapping("/login")
//    public String loginPage() {
//        return "login";
//    }
//
//    @GetMapping("/register")
//    public String registerPage() {
//        return "register";
//    }

    @GetMapping("/quizzes")
    public String quizzesPage() {
        return "quizzes";
    }

    @GetMapping("/quiz/{id}")
    public String quizPage() {
        return "quiz-details";
    }

    @GetMapping("/results")
    public String resultsPage() {
        return "results";
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "admin-dashboard";
    }




}