package com.guvi.onlinequiz.repository;

import com.guvi.onlinequiz.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void findByEmail() {

        User user =
                new User();

        user.setEmail(
                "test@gmail.com");

        userRepository.save(user);

        Optional<User> result =
                userRepository.findByEmail(
                        "test@gmail.com");

        assertTrue(result.isPresent());
    }
}