package com.guvi.onlinequiz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuizSubmissionResponse {

    private Integer score;
    private Integer totalQuestions;
}