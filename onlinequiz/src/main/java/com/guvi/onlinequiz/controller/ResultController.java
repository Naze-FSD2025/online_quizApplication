package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.entity.QuizAttempt;
import com.guvi.onlinequiz.service.ResultService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/results")
public class ResultController {

    private final ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    @GetMapping("/user/{userId}")
    public List<QuizAttempt> getResultsByUser(
            @PathVariable Integer userId) {

        return resultService.getResultsByUser(userId);
    }
}
