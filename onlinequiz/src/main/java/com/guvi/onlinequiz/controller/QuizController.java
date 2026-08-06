package com.guvi.onlinequiz.controller;


import com.guvi.onlinequiz.dto.QuizUpdateRequest;
import com.guvi.onlinequiz.entity.Quiz;
import com.guvi.onlinequiz.service.QuizDetailsService;
import com.guvi.onlinequiz.service.QuizService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;
import com.guvi.onlinequiz.dto.QuizDetailsDTO;
import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService quizService;
    private final QuizDetailsService quizDetailsService;

    public QuizController(
            QuizService quizService,
            QuizDetailsService quizDetailsService) {

        this.quizService = quizService;
        this.quizDetailsService = quizDetailsService;
    }

    @GetMapping
    public List<Quiz> getAllQuizzes() {

        System.out.println("=== QUIZ CONTROLLER HIT ===");

        return quizService.getAllQuizzes();
    }

    @GetMapping("/{quizId}")
    public QuizDetailsDTO getQuizById(
            @PathVariable Long quizId) {

        return quizDetailsService.getQuizDetails(quizId);
    }

    @Operation(summary = "Create Quiz (ADMIN only)")
    @PostMapping
    public Quiz createQuiz(@RequestBody Quiz quiz) {
        System.out.println("CREATE QUIZ API HIT");
        System.out.println("Quiz = " + quiz.getTitle());

        return quizService.saveQuiz(quiz);
    }

    @DeleteMapping("/{id}")
    public void deleteQuiz(
            @PathVariable Long id) {

        quizService.deleteQuiz(id);
    }

    @PutMapping("/{id}")
    public Quiz updateQuiz(

            @PathVariable Long id,

            @RequestBody
            QuizUpdateRequest request) {

        return quizService.updateQuiz(
                id,
                request);
    }



}