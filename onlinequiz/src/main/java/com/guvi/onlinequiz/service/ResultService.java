package com.guvi.onlinequiz.service;

import com.guvi.onlinequiz.entity.QuizAttempt;
import com.guvi.onlinequiz.repository.QuizAttemptRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ResultService {

    private final QuizAttemptRepository quizAttemptRepository;

    public ResultService(QuizAttemptRepository quizAttemptRepository) {
        this.quizAttemptRepository = quizAttemptRepository;
    }

    public List<QuizAttempt> getResultsByUser(Integer userId) {
        return quizAttemptRepository.findByUserId(userId);
    }
}
