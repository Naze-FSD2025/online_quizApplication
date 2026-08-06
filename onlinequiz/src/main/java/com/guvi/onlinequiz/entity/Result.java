package com.guvi.onlinequiz.entity;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "results")
@Data
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long quizId;

    private Integer score;

    private Integer totalQuestions;

    // Getters and Setters
}