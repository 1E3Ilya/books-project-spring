package org.example.booksprojectspring.service;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dto.ForumCreateDto;
import org.example.booksprojectspring.entity.Forum;
import org.example.booksprojectspring.entity.ForumMessage;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.repository.ForumMessageRepository;
import org.example.booksprojectspring.repository.ForumRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ForumService {

    private final ForumRepository forumRepository;
    private final ForumMessageRepository forumMessageRepository;
    private final UserService userService;

    public List<Forum> getAllForums() {
        return forumRepository.findAll();
    }
    public Forum getForumById(Long id) {
        return forumRepository.findById(id).orElse(null);
    }

    public Forum saveForum(ForumCreateDto forumDto) {

        Forum forum = new Forum()
                .setTitle(forumDto.getTitle())
                .setClosed(false)
                .setAuthor(userService.getCurrentUser())
                .setCreatedAt(LocalDate.now());

        return forumRepository.save(forum);
    }

    public void addMessageToForum(Long forumId, String content, User author) {
        forumMessageRepository.save(new ForumMessage()
                .setForum(forumRepository.findById(forumId).orElse(null))
                .setContent(content)
                .setMessageAuthor(author)
                .setCreatedAt(LocalDate.now()));
    }

}
