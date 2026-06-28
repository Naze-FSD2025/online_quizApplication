package com.guvi.onlinequiz.dto;

import lombok.Data;
import java.util.List;

@Data
public class QuizDetailsDTO {

    private Long id;
    private String title;
    private String description;
    private Integer duration;
    private List<QuestionDTO> questions;
}