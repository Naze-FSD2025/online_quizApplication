package com.guvi.onlinequiz.dto;

import lombok.Data;

@Data
public class AnswerRequest {

    private Long questionId;

    private Long selectedOptionId;
}