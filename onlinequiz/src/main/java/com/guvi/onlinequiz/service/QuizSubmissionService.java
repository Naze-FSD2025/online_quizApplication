package com.guvi.onlinequiz.service;

import com.guvi.onlinequiz.dto.QuizSubmissionRequest;
import com.guvi.onlinequiz.dto.QuizSubmissionResponse;
import com.guvi.onlinequiz.entity.*;
import com.guvi.onlinequiz.repository.*;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class QuizSubmissionService {

    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final QuizRepository quizRepository;
    private final QuizAttemptRepository quizAttemptRepository;

    public QuizSubmissionService(
            QuestionRepository questionRepository,
            UserRepository userRepository,
            QuizRepository quizRepository,
            QuizAttemptRepository quizAttemptRepository) {

        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.quizRepository = quizRepository;
        this.quizAttemptRepository = quizAttemptRepository;
    }

    public QuizSubmissionResponse submitQuiz(
            QuizSubmissionRequest request) {

        List<Question> questions =
                questionRepository.findByQuizId(request.getQuizId());

        int score = 0;

        for (Question question : questions) {

            Map<Long, String> answers = request.getAnswers();

            String selectedAnswer =
                    answers.get(question.getId());

            if (selectedAnswer != null &&
                    selectedAnswer.equalsIgnoreCase(
                            question.getCorrectOption())) {

                score++;
            }
        }

        User user =
                userRepository.findById(request.getUserId())
                        .orElseThrow();

        Quiz quiz =
                quizRepository.findById(request.getQuizId())
                        .orElseThrow();

        QuizAttempt attempt = new QuizAttempt();

        attempt.setUser(user);
        attempt.setQuiz(quiz);
        attempt.setScore(score);
        attempt.setSubmittedAt(LocalDateTime.now());

        quizAttemptRepository.save(attempt);

        return new QuizSubmissionResponse(
                score,
                questions.size()
        );
    }
}