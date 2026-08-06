package com.guvi.onlinequiz.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class QuizUpdateRequest {


        private String title;
        private String description;
        private Integer duration;

        // getters setters

}
