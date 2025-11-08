package org.example.booksprojectspring.service.integration;

import org.example.booksprojectspring.AbstractBooksProjectSpringBootTest;
import org.example.booksprojectspring.dictionary.UserStatus;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.repository.UserRepository;
import org.example.booksprojectspring.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class UserServiceIntegrationTest extends AbstractBooksProjectSpringBootTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    private User testUser;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        SecurityContextHolder.clearContext();

        testUser = new User();
        testUser.setEmail("test@example.com");
        testUser.setPassword("password");
        testUser.setFirstName("Test");
        testUser.setLastName("User");
        userRepository.save(testUser);
    }

    @Test
    void findAll_ShouldReturnAllUsers() {
        List<User> users = userService.findAll();
        assertFalse(users.isEmpty());
        assertEquals(users.size(), 1);
    }

    @Test
    void updateUser_ShouldUpdateUserData() {
        testUser.setFirstName("UpdatedName");
        userService.updateUser(testUser);

        User updatedUser = userRepository.findById(testUser.getId()).orElse(null);
        assertNotNull(updatedUser);
        assertEquals("UpdatedName", updatedUser.getFirstName());
    }

    @Test
    void changeUserStatus_ShouldChangeUserStatus() {

        UserStatus initialStatus = testUser.getStatus();
        userService.changeUserStatus(testUser.getId());

        User updatedUser = userRepository.findById(testUser.getId()).orElse(null);
        assertNotNull(updatedUser);
        assertNotEquals(initialStatus, updatedUser.getStatus());
        assertEquals(UserStatus.BLOCKED, updatedUser.getStatus());

    }

    @Test
    void getCurrentUser_ShouldReturnAuthenticatedUser() {

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                testUser.getEmail(),
                testUser.getPassword()
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        User currentUser = userService.getCurrentUser();
        assertNotNull(currentUser);
        assertEquals(testUser.getEmail(), currentUser.getEmail());
    }

    @Test
    void getCurrentUser_WhenUserNotFound_ShouldThrowException() {

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                "notexist@example.com",
                "password"
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        assertThrows(UsernameNotFoundException.class, () -> userService.getCurrentUser());
    }

    @Test
    void findByEmail_ShouldReturnUser() {
        Optional<User> foundUser = Optional.ofNullable(userService.findByEmail(testUser.getEmail()));
        assertTrue(foundUser.isPresent());
        assertEquals(testUser.getEmail(), foundUser.get().getEmail());
    }

    @Test
    void findByEmail_WhenUserNotFound_ShouldReturnNull() {
        User foundUser = userService.findByEmail("notexist@example.com");
        assertNull(foundUser);
    }
}
