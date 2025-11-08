package org.example.booksprojectspring.mapper;

import lombok.NoArgsConstructor;
import org.example.booksprojectspring.dictionary.UserRole;
import org.example.booksprojectspring.dictionary.UserStatus;
import org.example.booksprojectspring.dto.RegistrationFormDto;
import org.example.booksprojectspring.entity.User;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
public class UserMapper {
    public User mapToUser(RegistrationFormDto registrationFormDto, String hashedPassword) {
        return new User()
                .setEmail(registrationFormDto.getEmail())
                .setPassword(hashedPassword)
                .setFirstName(registrationFormDto.getFirstName())
                .setLastName(registrationFormDto.getSecondName())
                .setRole(UserRole.USER)
                .setStatus(UserStatus.ACTIVE);
    }
}