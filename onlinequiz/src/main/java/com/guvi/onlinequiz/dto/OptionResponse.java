package com.guvi.onlinequiz.dto;

public class OptionResponse {

    private Long id;
    private String optionText;

    public OptionResponse() {
    }

    public OptionResponse(Long id, String optionText) {
        this.id = id;
        this.optionText = optionText;
    }

    // getters and setters
}