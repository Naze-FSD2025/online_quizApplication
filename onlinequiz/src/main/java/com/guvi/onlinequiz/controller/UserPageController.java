package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.entity.Question;
import com.guvi.onlinequiz.entity.Option;
import com.guvi.onlinequiz.entity.Quiz;
import com.guvi.onlinequiz.entity.QuizAttempt;
import com.guvi.onlinequiz.repository.OptionRepository;
import com.guvi.onlinequiz.repository.QuizAttemptRepository;
import com.guvi.onlinequiz.repository.QuizRepository;
import com.guvi.onlinequiz.service.EmailService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
public class UserPageController {
    private final QuizRepository quizRepository;
    private final OptionRepository optionRepository;
    private final QuizAttemptRepository quizAttemptRepository;
    private final EmailService emailService;


    public UserPageController(
            QuizRepository quizRepository,
            OptionRepository optionRepository,
            QuizAttemptRepository quizAttemptRepository,
            EmailService emailService) {

        this.quizRepository = quizRepository;
        this.optionRepository = optionRepository;
        this.quizAttemptRepository = quizAttemptRepository;
        this.emailService = emailService;
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(
            Model model) {

        model.addAttribute(
                "quizzes",
                quizRepository.findAll());
        model.addAttribute(
                "totalAttempts",
                quizAttemptRepository.count());

        return "user-dashboard";
    }

    @GetMapping("/user/start-quiz/{quizId}")
    public String startQuiz(
            @PathVariable Long quizId,
            Model model) {

        Quiz quiz =
                quizRepository.findById(quizId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Quiz Not Found"));

        model.addAttribute(
                "quiz",
                quiz);

        return "start-quiz";
    }

    @PostMapping("/user/submit-quiz")
    public String submitQuiz(
            @RequestParam Long quizId,
            @RequestParam String email,
            HttpServletRequest request,
            Model model) {

        Quiz quiz =
                quizRepository.findById(quizId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Quiz Not Found"));

        int score = 0;

        for (Question question : quiz.getQuestions()) {

            String selectedOptionId =
                    request.getParameter(
                            "question_" + question.getId());

            if (selectedOptionId == null) {
                continue;
            }

            Long optionId =
                    Long.parseLong(
                            selectedOptionId);

            Option selectedOption =
                    optionRepository.findById(
                                    optionId)
                            .orElse(null);

            if (selectedOption != null &&
                    selectedOption.isCorrect()) {

                score++;
            }
        }

//        model.addAttribute(
//                "quiz",
//                quiz);
//
//        model.addAttribute(
//                "score",
//                score);
//
//        model.addAttribute(
//                "totalQuestions",
//                quiz.getQuestions().size());

        QuizAttempt attempt =
                new QuizAttempt();

        attempt.setQuiz(quiz);

        attempt.setScore(score);

        attempt.setSubmittedAt(
                LocalDateTime.now());

        quizAttemptRepository.save(
                attempt);

        // SEND EMAIL HERE
        try {

            emailService.sendQuizResultEmail(
                    email,
                    "Quiz User",
                    quiz.getTitle(),
                    score,
                    quiz.getQuestions().size());

        } catch (Exception e) {

            e.printStackTrace();
        }

        model.addAttribute("quiz", quiz);
        model.addAttribute("score", score);
        model.addAttribute(
                "totalQuestions",
                quiz.getQuestions().size());

        return "results";


    }

    @GetMapping("/user/history")
    public String quizHistory(
            Model model) {

        model.addAttribute(
                "attempts",
                quizAttemptRepository.findAll());

        return "quiz-history";
    }

    @GetMapping("/user/result/{attemptId}")
    public String viewResult(
            @PathVariable Long attemptId,
            Model model) {

        QuizAttempt attempt =
                quizAttemptRepository
                        .findById(attemptId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Attempt Not Found"));

        model.addAttribute(
                "attempt",
                attempt);

        return "view-result";
    }
}
