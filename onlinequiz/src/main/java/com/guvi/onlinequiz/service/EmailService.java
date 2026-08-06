package com.guvi.onlinequiz.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(
            JavaMailSender mailSender) {

        this.mailSender = mailSender;
    }

    public void sendRegistrationEmail(
            String toEmail,
            String username) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
                "Welcome to Online Quiz System");

        message.setText(

                "Hello " + username + ",\n\n"

                        + "Your account has been "
                        + "created successfully.\n\n"

                        + "You can now login and "
                        + "start taking quizzes.\n\n"

                        + "Regards,\n"
                        + "Online Quiz Team"
        );

        mailSender.send(message);
    }

    public void sendQuizResultEmail(
            String toEmail,
            String username,
            String quizTitle,
            int score,
            int totalQuestions) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
                "Quiz Result - " + quizTitle);

        message.setText(

                "Hello " + username + ",\n\n"

                        + "Quiz: "
                        + quizTitle
                        + "\n\n"

                        + "Score: "
                        + score
                        + "/"
                        + totalQuestions
                        + "\n\n"

                        + "Thank you for participating.\n\n"

                        + "Regards,\n"
                        + "Online Quiz Team"
        );

        mailSender.send(message);
    }

    public void sendPasswordResetEmail(
            String toEmail,
            String resetLink) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
                "Password Reset Request");

        message.setText(

                "Hello,\n\n"

                        + "Click the link below to "
                        + "reset your password:\n\n"

                        + resetLink

                        + "\n\n"

                        + "If you did not request "
                        + "this reset, ignore this email.\n\n"

                        + "Regards,\n"
                        + "Online Quiz Team"
        );

        mailSender.send(message);
    }
}