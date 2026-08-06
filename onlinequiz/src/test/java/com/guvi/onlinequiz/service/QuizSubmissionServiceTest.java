//package com.guvi.onlinequiz.service;
//
//import com.guvi.onlinequiz.dto.AnswerRequest;
//import com.guvi.onlinequiz.dto.QuizSubmissionRequest;
//import com.guvi.onlinequiz.dto.QuizSubmissionResponse;
//import com.guvi.onlinequiz.entity.Option;
//import com.guvi.onlinequiz.entity.Result;
//import com.guvi.onlinequiz.repository.OptionRepository;
//import com.guvi.onlinequiz.repository.ResultRepository;
//
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class QuizSubmissionServiceTest {
//
//    @Mock
//    private OptionRepository optionRepository;
//
//    @Mock
//    private ResultRepository resultRepository;
//
//    @InjectMocks
//    private QuizSubmissionService quizSubmissionService;
//
//    @Test
//    void shouldCalculateScoreForCorrectAnswer() {
//
//        Long userId = 3L;
//
//        QuizSubmissionRequest request =
//                new QuizSubmissionRequest();
//
//        request.setQuizId(2L);
//
//        AnswerRequest answer =
//                new AnswerRequest();
//
//        answer.setQuestionId(3L);
//        answer.setSelectedOptionId(5L);
//
//        request.setAnswers(List.of(answer));
//
//        Option option = new Option();
//        option.setId(5L);
//        option.setIsCorrect(true);
//
//        when(optionRepository.findById(5L))
//                .thenReturn(Optional.of(option));
//
//        QuizSubmissionResponse response =
//                quizSubmissionService.submitQuiz(
//                        userId,
//                        request);
//
//        assertNotNull(response);
//        assertEquals(1, response.getScore());
//        assertEquals(1, response.getTotalQuestions());
//
//        verify(resultRepository, times(1))
//                .save(any(Result.class));
//    }
//
//    @Test
//    void shouldReturnZeroForWrongAnswer() {
//
//        Long userId = 3L;
//
//        QuizSubmissionRequest request =
//                new QuizSubmissionRequest();
//
//        request.setQuizId(2L);
//
//        AnswerRequest answer =
//                new AnswerRequest();
//
//        answer.setQuestionId(3L);
//        answer.setSelectedOptionId(7L);
//
//        request.setAnswers(List.of(answer));
//
//        Option option = new Option();
//        option.setId(7L);
//        option.setIsCorrect(false);
//
//        when(optionRepository.findById(7L))
//                .thenReturn(Optional.of(option));
//
//        QuizSubmissionResponse response =
//                quizSubmissionService.submitQuiz(
//                        userId,
//                        request);
//
//        assertNotNull(response);
//        assertEquals(0, response.getScore());
//        assertEquals(1, response.getTotalQuestions());
//
//        verify(resultRepository, times(1))
//                .save(any(Result.class));
//    }
//}