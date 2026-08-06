package com.guvi.onlinequiz.service;

import com.guvi.onlinequiz.dto.QuestionRequest;
import com.guvi.onlinequiz.dto.QuestionUpdateRequest;
import com.guvi.onlinequiz.entity.Question;
import com.guvi.onlinequiz.entity.Quiz;
import com.guvi.onlinequiz.repository.QuestionRepository;
import com.guvi.onlinequiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;

    public QuestionService(
            QuestionRepository questionRepository,
            QuizRepository quizRepository) {

        this.questionRepository = questionRepository;
        this.quizRepository = quizRepository;
    }

    public Question createQuestion(
            QuestionRequest request) {

        Quiz quiz = quizRepository.findById(
                        request.getQuizId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Quiz not found"));

        Question question = new Question();

        question.setQuestionText(
                request.getQuestionText());

        question.setQuiz(quiz);

        return questionRepository.save(question);
    }

    public void deleteQuestion(Long id) {

        Question question =
                questionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question not found with ID: " + id));

        questionRepository.delete(question);
    }

    public Question updateQuestion(
            Long id,
            QuestionUpdateRequest request) {

        Question question =
                questionRepository.findById(id)
                        .orElseThrow(()  ->
                                new RuntimeException(
                                        "Question not found"));


        question.setQuestionText(
                request.getQuestionText());

        return questionRepository.save(
                question);
    }

    public List<Question> getAllQuestions() {

        return questionRepository.findAll();
    }

    public List<Question> getQuestionsByQuiz(Long quizId) {

        return questionRepository.findByQuizId(quizId);
    }
}