package org.example.booksprojectspring.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import okhttp3.*;
import org.example.booksprojectspring.entity.PasswordResetCode;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.repository.PasswordResetCodeRepository;
import org.example.booksprojectspring.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
@Transactional
public class PasswordResetService {

    private final PasswordResetCodeRepository codeRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Map<String, PasswordResetToken> resetTokens = new HashMap<>();

    private static final String BREVO_API_KEY = "";
    private static final String BREVO_URL = "https://api.brevo.com/v3/smtp/email";

    public void sendResetCodeToEmail(String email) {
        String resetCode = generateRandomCode();
        saveResetCode(email, resetCode);

        OkHttpClient client = new OkHttpClient();

        String json = """
                {
                  "sender": {"name":"MyApp","email":"mronilya13@gmail.com"},
                  "to": [{"email":"%s"}],
                  "subject":"Reset code",
                  "textContent":"Your code is %s"
                }
        """.formatted(email, resetCode);

        Request request = new Request.Builder()
                .url(BREVO_URL)
                .addHeader("Content-Type", "application/json")
                .addHeader("api-key", BREVO_API_KEY)
                .post(RequestBody.create(MediaType.get("application/json"), json))
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new RuntimeException("Ошибка отправки письма: " + response.code() + " - " + response.body().string());
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка HTTP-запроса к Brevo", e);
        }
    }


    private void saveResetCode(String email, String code) {
        PasswordResetCode entity = new PasswordResetCode(email, code);
        codeRepository.save(entity);
    }

    public boolean validateResetCode(String email, String code) {
        codeRepository.deleteExpiredCodes(LocalDateTime.now());
        Optional<PasswordResetCode> resetCodeOptional = codeRepository.findByEmailAndCode(email, code);
        if (resetCodeOptional.isPresent()) {
            codeRepository.delete(resetCodeOptional.get());
            return true;
        }
        return false;
    }

    public String generateRandomCode() {
        return String.valueOf(ThreadLocalRandom.current().nextInt(100000, 999999));
    }

    public String generatePasswordResetToken(String email) {
        String token = UUID.randomUUID().toString();
        resetTokens.put(token, new PasswordResetToken(email, LocalDateTime.now().plusHours(1)));
        return token;
    }

    public boolean resetPassword(String token, String newPassword) {
        PasswordResetToken resetToken = resetTokens.get(token);

        if (resetToken == null || resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            return false;
        }

        User user = userRepository.findByEmail(resetToken.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        resetTokens.remove(token);

        return true;
    }

    @Data
    @AllArgsConstructor
    private static class PasswordResetToken {
        private String email;
        private LocalDateTime expiryDate;
    }
}
