package org.example.booksprojectspring.repository;

import org.example.booksprojectspring.entity.ForumMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ForumMessageRepository extends JpaRepository<ForumMessage, Long> {
}
