package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.dto.*;
import com.guvi.onlinequiz.security.CustomUserDetails;
import com.guvi.onlinequiz.service.QuizSubmissionService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quizzes")
public class QuizSubmissionController {

    private final QuizSubmissionService quizSubmissionService;

    public QuizSubmissionController(
            QuizSubmissionService quizSubmissionService) {

        this.quizSubmissionService = quizSubmissionService;
    }

    @PostMapping("/submit")
    public QuizSubmissionResponse submitQuiz(

            @AuthenticationPrincipal
            CustomUserDetails user,

            @RequestBody
            QuizSubmissionRequest request) {

        System.out.println("USER = " + user);

        return quizSubmissionService.submitQuiz(
                user.getUserId(),
                request
        );
    }
}