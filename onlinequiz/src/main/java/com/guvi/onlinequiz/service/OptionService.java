package com.guvi.onlinequiz.service;

import com.guvi.onlinequiz.dto.OptionRequest;
import com.guvi.onlinequiz.dto.OptionUpdateRequest;
import com.guvi.onlinequiz.entity.Option;
import com.guvi.onlinequiz.entity.Question;
import com.guvi.onlinequiz.repository.OptionRepository;
import com.guvi.onlinequiz.repository.QuestionRepository;
import org.springframework.stereotype.Service;

@Service
public class OptionService {

    private final OptionRepository optionRepository;
    private final QuestionRepository questionRepository;

    public OptionService(
            OptionRepository optionRepository,
            QuestionRepository questionRepository) {

        this.optionRepository = optionRepository;
        this.questionRepository = questionRepository;
    }

    public Option addOption(
            OptionRequest request) {

        Question question =
                questionRepository
                        .findById(request.getQuestionId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question not found"));

        Option option = new Option();

        option.setOptionText(
                request.getOptionText());

        option.setIsCorrect(
                request.isCorrect());

        option.setQuestion(question);

        return optionRepository.save(option);
    }

    public void deleteOption(Long id) {

        optionRepository.deleteById(id);
    }

    public Option updateOption(
            Long id,
            OptionUpdateRequest request) {

        Option option =
                optionRepository.findById(id)
                        .orElseThrow();

        option.setOptionText(
                request.getOptionText());

        option.setIsCorrect(
                request.getCorrect());

        return optionRepository.save(
                option);
    }
}