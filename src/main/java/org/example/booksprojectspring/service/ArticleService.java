package org.example.booksprojectspring.service;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.entity.Article;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.repository.ArticleRepository;
import org.example.booksprojectspring.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;

    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    public Article findById(Long id) {
        return articleRepository.findById(id).orElse(null);
    }

    public Map<String, Object> toggleLike(Long articleId, String email) {
        Article article = articleRepository.findById(articleId).orElseThrow();
        User user = userRepository.findByEmail(email).orElseThrow();

        boolean liked;

        if (user.getLikedArticles().contains(article)) {
            user.getLikedArticles().remove(article);
            article.setCountOfLikes(article.getCountOfLikes() - 1);
            liked = false;
        } else {
            user.getLikedArticles().add(article);
            article.setCountOfLikes(article.getCountOfLikes() + 1);
            liked = true;
        }

        articleRepository.save(article);
        userRepository.save(user);

        return Map.of("liked", liked, "likesCount", article.getCountOfLikes());
    }

    public List<Article> findAllByOrderByCountOfLikesAsc(){
        return articleRepository.findAllByOrderByCountOfLikesAsc();
    }

    public List<Article> findAllByOrderByCountOfLikesDesc(){
        return articleRepository.findAllByOrderByCountOfLikesDesc();
    }

    public List<Article> getRecommendedArticles(User user) {
        return articleRepository.findArticlesNotLikedByUser(user.getId());
    }

}
