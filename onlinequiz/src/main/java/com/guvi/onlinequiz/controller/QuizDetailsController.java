package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.dto.QuizDetailsDTO;
import com.guvi.onlinequiz.service.QuizDetailsService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quizzes")
public class QuizDetailsController {

    private final QuizDetailsService service;

    public QuizDetailsController(
            QuizDetailsService service) {

        this.service = service;
    }

    @GetMapping("/{quizId}/full")
    public QuizDetailsDTO getQuizDetails(
            @PathVariable Long quizId) {

        return service.getQuizDetails(quizId);
    }
}