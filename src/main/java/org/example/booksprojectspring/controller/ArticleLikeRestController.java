package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.service.ArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/articles")
public class ArticleLikeRestController {

    private final ArticleService articleService;

    @PostMapping("/{id}/like")
    public ResponseEntity<Map<String, Object>> toggleLike(@PathVariable Long id, Principal principal) {
        Map<String, Object> response = articleService.toggleLike(id, principal.getName());
        return ResponseEntity.ok(response);
    }
}