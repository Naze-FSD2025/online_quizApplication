package com.guvi.onlinequiz.repository;

import com.guvi.onlinequiz.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
}
