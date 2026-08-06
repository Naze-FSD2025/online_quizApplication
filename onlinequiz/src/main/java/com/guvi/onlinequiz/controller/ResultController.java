package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.entity.Result;
import com.guvi.onlinequiz.repository.ResultRepository;
import com.guvi.onlinequiz.security.CustomUserDetails;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
public class ResultController {

    private final ResultRepository resultRepository;

    public ResultController(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    @GetMapping("/my-results")
    public List<Result> getMyResults(
            @AuthenticationPrincipal CustomUserDetails user) {

        return resultRepository.findByUserId(
                user.getUserId()
        );
    }

    @GetMapping("/leaderboard")
    public List<Result> getLeaderboard() {

        return resultRepository
                .findAllByOrderByScoreDesc();
    }
}