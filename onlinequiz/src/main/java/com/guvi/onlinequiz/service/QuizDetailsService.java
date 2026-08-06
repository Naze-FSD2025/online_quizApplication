package com.guvi.onlinequiz.service;

import com.guvi.onlinequiz.dto.*;
import com.guvi.onlinequiz.dto.Option;
import com.guvi.onlinequiz.dto.Question;
import com.guvi.onlinequiz.entity.*;
import com.guvi.onlinequiz.repository.*;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizDetailsService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;

    public QuizDetailsService(
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            OptionRepository optionRepository) {

        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.optionRepository = optionRepository;
    }

    public QuizDetailsDTO getQuizDetails(Long quizId) {

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Quiz not found with id: " + quizId));

        QuizDetailsDTO dto = new QuizDetailsDTO();

        dto.setId(quiz.getId());
        dto.setTitle(quiz.getTitle());
        dto.setDescription(quiz.getDescription());
        dto.setDuration(quiz.getDuration());

        List<Question> questionDTOs =
                questionRepository.findByQuizId(quizId)
                        .stream()
                        .map(question -> {

                            Question qdto =
                                    new Question();

                            qdto.setId(question.getId());
                            qdto.setQuestionText(
                                    question.getQuestionText());

                            List<Option> optionDTOs =
                                    optionRepository
                                            .findByQuestionId(
                                                    question.getId())
                                            .stream()
                                            .map(option ->
                                                    new Option(
                                                            option.getId(),
                                                            option.getOptionText()
                                                    ))
                                            .collect(Collectors.toList());

                            qdto.setOptions(optionDTOs);

                            return qdto;
                        })
                        .collect(Collectors.toList());

        dto.setQuestions(questionDTOs);

        return dto;
    }
}