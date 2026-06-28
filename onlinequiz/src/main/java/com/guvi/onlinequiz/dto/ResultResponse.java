package com.guvi.onlinequiz.dto;

import java.time.LocalDateTime;

public record ResultResponse(
        Long quizId,
        String quizTitle,
        Integer score,
        LocalDateTime submittedAt
) {}