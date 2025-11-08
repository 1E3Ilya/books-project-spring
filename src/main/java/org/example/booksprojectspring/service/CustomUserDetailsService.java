package org.example.booksprojectspring.service;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.details.CustomUserDetails;
import org.example.booksprojectspring.dictionary.UserStatus;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.repository.UserRepository;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException, LockedException {

        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));

        if (user.getStatus() == UserStatus.BLOCKED) {
            throw new LockedException("Аккаунт заблокирован");
        }

        return new CustomUserDetails(user);
    }
}
