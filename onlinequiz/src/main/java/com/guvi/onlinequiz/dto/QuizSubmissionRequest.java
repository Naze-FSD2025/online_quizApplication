package com.guvi.onlinequiz.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class QuizSubmissionRequest {

    private Integer userId;
    private Long quizId;
    private List<AnswerRequest> answers;
    // Question ID -> Selected Answer
   // private Map<Long, String> answers;
}