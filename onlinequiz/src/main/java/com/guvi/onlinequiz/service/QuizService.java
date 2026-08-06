package com.guvi.onlinequiz.service;

import com.guvi.onlinequiz.dto.QuizUpdateRequest;
import com.guvi.onlinequiz.entity.Quiz;
import com.guvi.onlinequiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public Quiz saveQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public void deleteQuiz(Long id) {

        quizRepository.deleteById(id);
    }

    public Quiz updateQuiz(
            Long id,
            QuizUpdateRequest request) {

        Quiz quiz =
                quizRepository.findById(id)
                        .orElseThrow();

        quiz.setTitle(
                request.getTitle());

        quiz.setDescription(
                request.getDescription());

        quiz.setDuration(
                request.getDuration());

        return quizRepository.save(quiz);
    }
}
