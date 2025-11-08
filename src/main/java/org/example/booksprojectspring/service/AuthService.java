package org.example.booksprojectspring.service;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dto.RegistrationFormDto;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.exception.UserAlreadyExistException;
import org.example.booksprojectspring.mapper.UserMapper;
import org.example.booksprojectspring.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public void register(RegistrationFormDto registrationFormDto) {

        if (userRepository.findByEmail(registrationFormDto.getEmail()).isPresent()) {
            throw new UserAlreadyExistException("user already exist");
        }

        String hashedPassword = passwordEncoder.encode(registrationFormDto.getPassword());
        User user = userMapper.mapToUser(registrationFormDto, hashedPassword);
        user.setRegistrationDate(LocalDate.now());
        userRepository.save(user);
    }


}
