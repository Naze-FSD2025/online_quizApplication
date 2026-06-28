package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.dto.*;
import com.guvi.onlinequiz.service.QuizSubmissionService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quizzes")
public class QuizSubmissionController {

    private final QuizSubmissionService service;

    public QuizSubmissionController(
            QuizSubmissionService service) {

        this.service = service;
    }

    @PostMapping("/submit")
    public QuizSubmissionResponse submitQuiz(
            @RequestBody QuizSubmissionRequest request) {

        return service.submitQuiz(request);
    }
}