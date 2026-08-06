package com.guvi.onlinequiz.service;

import com.guvi.onlinequiz.dto.DashboardStatsResponse;
import com.guvi.onlinequiz.repository.QuestionRepository;
import com.guvi.onlinequiz.repository.QuizRepository;
import com.guvi.onlinequiz.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;

    public DashboardService(
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            UserRepository userRepository) {

        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
    }

    public DashboardStatsResponse getStats() {

        long totalQuizzes =
                quizRepository.count();

        long totalQuestions =
                questionRepository.count();

        long totalUsers =
                userRepository.count();

        long totalAttempts = 0; // update later

        return new DashboardStatsResponse(
                totalQuizzes,
                totalQuestions,
                totalUsers,
                totalAttempts
        );
    }
}