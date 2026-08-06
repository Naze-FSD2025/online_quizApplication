package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.dto.QuestionRequest;
import com.guvi.onlinequiz.dto.QuestionUpdateRequest;
import com.guvi.onlinequiz.entity.Question;
import com.guvi.onlinequiz.service.QuestionService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(
            QuestionService questionService) {

        this.questionService = questionService;
    }

    @PostMapping
    public Question createQuestion(
            @RequestBody
            QuestionRequest request) {

        return questionService
                .createQuestion(request);
    }

    @DeleteMapping("/{id}")
    public void deleteQuestion(
            @PathVariable Long id) {

        questionService.deleteQuestion(id);
    }

    @PutMapping("/{id}")
    public Question updateQuestion(

            @PathVariable Long id,

            @RequestBody
            QuestionUpdateRequest request) {

        return questionService
                .updateQuestion(
                        id,
                        request);
    }

    @GetMapping
    public List<Question> getAllQuestions() {

        return questionService
                .getAllQuestions();
    }

    @GetMapping("/quiz/{quizId}")
    public List<Question> getQuestionsByQuiz(
            @PathVariable Long quizId) {

        return questionService
                .getQuestionsByQuiz(quizId);
    }
}