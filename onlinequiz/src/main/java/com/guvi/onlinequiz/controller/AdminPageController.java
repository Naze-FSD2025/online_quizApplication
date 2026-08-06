package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.entity.Quiz;
import com.guvi.onlinequiz.entity.User;
import com.guvi.onlinequiz.repository.OptionRepository;
import com.guvi.onlinequiz.repository.QuestionRepository;
import com.guvi.onlinequiz.repository.QuizRepository;
import com.guvi.onlinequiz.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.guvi.onlinequiz.entity.Question;
import com.guvi.onlinequiz.entity.Option;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminPageController {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final OptionRepository optionRepository;

    public AdminPageController(
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            UserRepository userRepository,
            OptionRepository optionRepository) {

        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.optionRepository = optionRepository;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser");

        if (user == null) {

            return "redirect:/login";
        }

        if (!"ADMIN".equals(
                user.getRole())) {

            return "redirect:/login";
        }

        model.addAttribute(
                "totalQuizzes",
                quizRepository.count());

        model.addAttribute("totalQuestions", questionRepository.count());
        model.addAttribute("totalUsers", userRepository.count());
        model.addAttribute("totalAttempts", 0);

        return "admin-dashboard";
    }

    @GetMapping("/admin/manage-quizzes")
    public String manageQuizzes(Model model) {

        model.addAttribute(
                "quizzes",
                quizRepository.findAll());

        return "manage-quizzes";
    }

    @GetMapping("/admin/edit-quiz/{id}")
    public String editQuiz(
            @PathVariable Long id,
            Model model) {

        Quiz quiz =
                quizRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Quiz Not Found"));

        model.addAttribute(
                "quiz",
                quiz);

        return "edit-quiz";
    }

    @PostMapping("/admin/edit-quiz/{id}")
    public String updateQuiz(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam Integer duration) {

        Quiz quiz =
                quizRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Quiz Not Found"));

        quiz.setTitle(title);
        quiz.setDescription(description);
        quiz.setDuration(duration);

        quizRepository.save(quiz);

        return "redirect:/admin/manage-quizzes";
    }

    @GetMapping("/admin/manage-questions")
    public String manageQuestions(
            @RequestParam Long quizId,
            Model model) {

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() ->
                        new RuntimeException("Quiz Not Found"));

        model.addAttribute("quiz", quiz);

        model.addAttribute(
                "questions",
                questionRepository.findByQuizId(quizId));

        return "manage-questions";
    }

    @PostMapping("/admin/delete-question/{id}")
    public String deleteQuestion(
            @PathVariable Long id) {

        Question question =
                questionRepository.findById(id)
                        .orElseThrow();

        Long quizId =
                question.getQuiz().getId();

        questionRepository.delete(question);

        return "redirect:/admin/manage-questions?quizId="
                + quizId;
    }

    @GetMapping("/admin/manage-options")
    public String manageOptions(
            @RequestParam Long questionId,
            Model model) {

        Question question =
                questionRepository.findById(questionId)
                        .orElseThrow();

        model.addAttribute(
                "question",
                question);

        model.addAttribute(
                "options",
                question.getOptions());

        return "manage-options";
    }

    @PostMapping("/admin/delete-option/{id}")
    public String deleteOption(
            @PathVariable Long id) {

        Option option =
                optionRepository.findById(id)
                        .orElseThrow();

        Long questionId =
                option.getQuestion().getId();

        optionRepository.delete(option);

        return "redirect:/admin/manage-options?questionId="
                + questionId;
    }

    @GetMapping("/admin/edit-option/{id}")
    public String editOption(
            @PathVariable Long id,
            Model model) {

        Option option =
                optionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Option Not Found"));

        model.addAttribute(
                "option",
                option);

        return "edit-option";
    }

    @PostMapping("/admin/edit-option/{id}")
    public String updateOption(
            @PathVariable Long id,
            @RequestParam String optionText,
            @RequestParam Boolean isCorrect) {

        Option option =
                optionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Option Not Found"));

        option.setOptionText(optionText);

        option.setIsCorrect(isCorrect);

        optionRepository.save(option);

        Long questionId =
                option.getQuestion().getId();

        return "redirect:/admin/manage-options?questionId="
                + questionId;
    }

    @GetMapping("/admin/edit-question/{id}")
    public String editQuestion(
            @PathVariable Long id,
            Model model) {

        Question question =
                questionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question Not Found"));

        model.addAttribute(
                "question",
                question);

        return "edit-question";
    }

    @PostMapping("/admin/edit-question/{id}")
    public String updateQuestion(
            @PathVariable Long id,
            @RequestParam String questionText) {

        Question question =
                questionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question Not Found"));

        question.setQuestionText(
                questionText);

        questionRepository.save(
                question);

        Long quizId =
                question.getQuiz().getId();

        return "redirect:/admin/manage-questions?quizId="
                + quizId;
    }

    @GetMapping("/admin/add-question")
    public String addQuestionPage(
            Model model) {

        model.addAttribute(
                "quizzes",
                quizRepository.findAll());

        return "add-question";
    }

    @PostMapping("/admin/add-question")
    public String saveQuestion(
            @RequestParam Long quizId,
            @RequestParam String questionText) {

        Quiz quiz =
                quizRepository.findById(quizId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Quiz Not Found"));

        Question question =
                new Question();

        question.setQuestionText(
                questionText);

        question.setQuiz(
                quiz);

        questionRepository.save(
                question);

        return "redirect:/admin/manage-questions?quizId="
                + quizId;
    }

    @GetMapping("/admin/add-option")
    public String addOptionPage(
            Model model) {

        model.addAttribute(
                "questions",
                questionRepository.findAll());

        return "add-option";
    }

    @PostMapping("/admin/add-option")
    public String saveOption(
            @RequestParam Long questionId,
            @RequestParam String optionText,
            @RequestParam Boolean isCorrect) {

        Question question =
                questionRepository.findById(questionId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question Not Found"));

        Option option =
                new Option();

        option.setOptionText(optionText);

        option.setIsCorrect(isCorrect);

        option.setQuestion(question);

        optionRepository.save(option);

        return "redirect:/admin/manage-options?questionId="
                + questionId;
    }

    @GetMapping("/admin/create-quiz")
    public String createQuizPage() {

        return "create-quiz";
    }

    @PostMapping("/admin/create-quiz")
    public String saveQuiz(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam Integer duration) {

        Quiz quiz = new Quiz();

        quiz.setTitle(title);
        quiz.setDescription(description);
        quiz.setDuration(duration);

        quizRepository.save(quiz);

        return "redirect:/admin/manage-quizzes";
    }
    @PostMapping("/admin/delete-quiz/{id}")
    public String deleteQuiz(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        Quiz quiz =
                quizRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Quiz Not Found"));

        quizRepository.delete(quiz);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Quiz deleted successfully!");

        return "redirect:/admin/manage-quizzes";
    }

    private User getLoggedInUser(
            HttpSession session) {

        return (User) session.getAttribute(
                "loggedInUser");
    }

}