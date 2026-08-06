//package com.guvi.onlinequiz.service;
//
//import com.guvi.onlinequiz.dto.LoginRequest;
//import com.guvi.onlinequiz.dto.LoginResponse;
//import com.guvi.onlinequiz.dto.RegisterRequest;
//import com.guvi.onlinequiz.entity.User;
//import com.guvi.onlinequiz.repository.UserRepository;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class AuthServiceTest {
//
//    @Mock
//    private UserRepository userRepository;
//
//    @Mock
//    private PasswordEncoder passwordEncoder;
//
//    @Mock
//    private JwtService jwtService;
//
//    @Mock
//    private EmailService emailService;
//
//    @InjectMocks
//    private AuthService authService;
//
//    @Test
//    void registerUserSuccess() {
//
//        RegisterRequest request = new RegisterRequest();
//
//        request.setUsername("Noor");
//        request.setEmail("noor@gmail.com");
//        request.setPassword("password123");
//
//        when(userRepository.existsByEmail(
//                request.getEmail()))
//                .thenReturn(false);
//
//        when(passwordEncoder.encode(
//                request.getPassword()))
//                .thenReturn("encodedPassword");
//
//        User savedUser = new User();
//
//        savedUser.setId(1L);
//        savedUser.setUsername("Noor");
//        savedUser.setEmail("noor@gmail.com");
//        savedUser.setPassword("encodedPassword");
//
//        when(userRepository.save(any(User.class)))
//                .thenReturn(savedUser);
//
//        User result =
//                authService.register(request);
//
//        assertNotNull(result);
//        assertEquals(
//                "noor@gmail.com",
//                result.getEmail());
//
//        verify(userRepository)
//                .save(any(User.class));
//    }
//
//    @Test
//    void loginSuccess() {
//
//        LoginRequest request =
//                new LoginRequest();
//
//        request.setEmail(
//                "noor@gmail.com");
//
//        request.setPassword(
//                "password123");
//
//        User user = new User();
//
//        user.setEmail(
//                "noor@gmail.com");
//
//        user.setPassword(
//                "encodedPassword");
//
//        when(userRepository.findByEmail(
//                "noor@gmail.com"))
//                .thenReturn(Optional.of(user));
//
//        when(passwordEncoder.matches(
//                "password123",
//                "encodedPassword"))
//                .thenReturn(true);
//
//        when(jwtService.generateToken(
//                "noor@gmail.com"))
//                .thenReturn("jwt-token");
//
//        LoginResponse response =
//                authService.login(request);
//
//        assertNotNull(response);
//        assertEquals(
//                "jwt-token",
//                response.getToken());
//    }
//
//    @Test
//    void loginInvalidPassword() {
//
//        LoginRequest request =
//                new LoginRequest();
//
//        request.setEmail(
//                "noor@gmail.com");
//
//        request.setPassword(
//                "wrongPassword");
//
//        User user = new User();
//
//        user.setEmail(
//                "noor@gmail.com");
//
//        user.setPassword(
//                "encodedPassword");
//
//        when(userRepository.findByEmail(
//                "noor@gmail.com"))
//                .thenReturn(Optional.of(user));
//
//        when(passwordEncoder.matches(
//                "wrongPassword",
//                "encodedPassword"))
//                .thenReturn(false);
//
//        RuntimeException exception =
//                assertThrows(
//                        RuntimeException.class,
//                        () -> authService.login(request));
//
//        assertEquals(
//                "Invalid password",
//                exception.getMessage());
//    }
//}