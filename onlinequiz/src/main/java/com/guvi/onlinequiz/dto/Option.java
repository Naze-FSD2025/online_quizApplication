package com.guvi.onlinequiz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Option {

    private Long id;
    private String optionText;
}