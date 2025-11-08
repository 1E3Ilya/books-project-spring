package org.example.booksprojectspring.repository;

import org.example.booksprojectspring.entity.PasswordResetCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PasswordResetCodeRepository extends JpaRepository<PasswordResetCode, Long> {

    Optional<PasswordResetCode> findByEmailAndCode(String email, String code);

    @Modifying
    @Query("DELETE FROM PasswordResetCode p WHERE p.expiryDate < :currentDate")
    void deleteExpiredCodes(LocalDateTime currentDate);
}
