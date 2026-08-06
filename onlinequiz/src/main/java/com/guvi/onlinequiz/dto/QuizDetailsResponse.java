package com.guvi.onlinequiz.dto;

import java.util.List;

public class QuizDetailsResponse {

    private Long id;
    private String title;
    private String description;
    private Integer duration;

    private List<QuestionResponse> questions;

    public QuizDetailsResponse() {
    }

    public QuizDetailsResponse(
            Long id,
            String title,
            String description,
            Integer duration,
            List<QuestionResponse> questions) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.duration = duration;
        this.questions = questions;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public List<QuestionResponse> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuestionResponse> questions) {
        this.questions = questions;
    }
}