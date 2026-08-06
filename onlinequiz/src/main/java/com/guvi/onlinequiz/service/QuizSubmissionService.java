package com.guvi.onlinequiz.service;

import com.guvi.onlinequiz.dto.*;
import com.guvi.onlinequiz.entity.Option;
import com.guvi.onlinequiz.entity.Result;
import com.guvi.onlinequiz.repository.OptionRepository;
import com.guvi.onlinequiz.repository.ResultRepository;

import org.springframework.stereotype.Service;

@Service
public class QuizSubmissionService {

    private final OptionRepository optionRepository;
    private final ResultRepository resultRepository;

    public QuizSubmissionService(
            OptionRepository optionRepository,
            ResultRepository resultRepository) {

        this.optionRepository = optionRepository;
        this.resultRepository = resultRepository;
    }

    public QuizSubmissionResponse submitQuiz(
            Long userId,
            QuizSubmissionRequest request) {

        int score = 0;

        for (AnswerRequest answer : request.getAnswers()) {

            Option selectedOption =
                    optionRepository.findById(
                                    answer.getSelectedOptionId())
                            .orElseThrow();

            if (Boolean.TRUE.equals(selectedOption.getIsCorrect())) {
                score++;
            }
        }

        Result result = new Result();

        result.setUserId(userId);
        result.setQuizId(request.getQuizId());
        result.setScore(score);
        result.setTotalQuestions(
                request.getAnswers().size());

        resultRepository.save(result);

        return new QuizSubmissionResponse(
                score,
                request.getAnswers().size()
        );
    }
}