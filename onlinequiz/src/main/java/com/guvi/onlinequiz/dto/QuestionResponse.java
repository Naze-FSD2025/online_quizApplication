package com.guvi.onlinequiz.dto;

import java.util.List;

public class QuestionResponse {

    private Long id;
    private String questionText;
    private List<OptionResponse> options;

    public QuestionResponse() {
    }

    public QuestionResponse(
            Long id,
            String questionText,
            List<OptionResponse> options) {

        this.id = id;
        this.questionText = questionText;
        this.options = options;
    }

    // getters and setters
}