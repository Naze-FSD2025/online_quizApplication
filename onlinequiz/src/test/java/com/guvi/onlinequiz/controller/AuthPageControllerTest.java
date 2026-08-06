package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.controller.AuthPageController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(AuthPageController.class)
public class AuthPageControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void loginPageLoads()
            throws Exception {

        mockMvc.perform(
                        get("/login"))
                .andExpect(
                        status().isOk())
                .andExpect(
                        view().name("login"));
    }
}