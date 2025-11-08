package org.example.booksprojectspring.dto;

import lombok.Data;
import org.example.booksprojectspring.entity.User;

import java.time.LocalDateTime;

@Data
public class ForumDto{
    private Long id;
    private String title;
    private User author;
    private LocalDateTime createdAt;
    private int messageCount;
}
