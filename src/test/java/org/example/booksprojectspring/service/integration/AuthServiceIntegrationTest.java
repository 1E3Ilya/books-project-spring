package org.example.booksprojectspring.service.integration;

import jakarta.annotation.PostConstruct;
import org.example.booksprojectspring.AbstractBooksProjectSpringBootTest;
import org.example.booksprojectspring.dto.RegistrationFormDto;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.exception.UserAlreadyExistException;
import org.example.booksprojectspring.repository.UserRepository;
import org.example.booksprojectspring.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class AuthServiceIntegrationTest extends AbstractBooksProjectSpringBootTest {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    void clearDb() {
        userRepository.deleteAll();
    }

    @Test
    public void registerUserPositiveTest() {

        RegistrationFormDto form = new RegistrationFormDto()
                .setEmail("test@email.ru")
                .setPassword("Password123!")
                .setFirstName("Ivan")
                .setSecondName("Ivanov");

        authService.register(form);

        User savedUser = userRepository.findByEmail(form.getEmail()).orElseThrow();

        assertEquals(form.getFirstName(), savedUser.getFirstName());
        assertTrue(passwordEncoder.matches(form.getPassword(), savedUser.getPassword()));

    }

    @Test
    public void registerUserNegativeTestThrowUserAlreadyExistsException() {

        RegistrationFormDto form = new RegistrationFormDto()
                .setEmail("test@email.ru")
                .setPassword("Password123!")
                .setFirstName("Ivan")
                .setSecondName("Ivanov");

        authService.register(form);

        assertThrows(UserAlreadyExistException.class, () -> authService.register(form));
    }

}
