package com.guvi.onlinequiz.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "quizzes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Quiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Integer duration;

    @OneToMany(
            mappedBy = "quiz",
            cascade = CascadeType.ALL,
            //orphanRemoval = true
            fetch = FetchType.EAGER
    )
    private List<Question> questions;
}
