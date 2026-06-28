package com.guvi.onlinequiz.dto;

import lombok.Data;
import java.util.Map;

@Data
public class QuizSubmissionRequest {

    private Integer userId;
    private Long quizId;

    // Question ID -> Selected Answer
    private Map<Long, String> answers;
}