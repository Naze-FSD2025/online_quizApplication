package com.guvi.onlinequiz.config;

import com.guvi.onlinequiz.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

    @ModelAttribute("loggedInUser")
    public User loggedInUser(
            HttpSession session) {

        return (User)
                session.getAttribute(
                        "loggedInUser");
    }
}