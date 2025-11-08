package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.entity.Article;
import org.example.booksprojectspring.service.ArticleService;
import org.example.booksprojectspring.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/articles")
@RequiredArgsConstructor
public class ArticlesController {

    private final ArticleService articleService;
    private final UserService userService;

    @GetMapping
    public String getArticles(
            @RequestParam(name = "sort", required = false) String sort,
            Model model) {

        List<Article> articles;

        if ("asc".equalsIgnoreCase(sort)) {
            articles = articleService.findAllByOrderByCountOfLikesAsc();
        } else if ("desc".equalsIgnoreCase(sort)) {
            articles = articleService.findAllByOrderByCountOfLikesDesc();
        } else {
            articles = articleService.findAll();
        }

        model.addAttribute("articles", articles);
        model.addAttribute("sort", sort != null ? sort : "");
        return "articles";
    }

    @GetMapping("/{id}")
    public String getArticle(@PathVariable Long id, Model model) {
        model.addAttribute("article", articleService.findById(id));
        return "article";
    }
    @GetMapping("/recommended")
    public String getRecommendedArticles(Model model, Principal principal) {
        List<Article> recommendedArticles = articleService.getRecommendedArticles(userService.findByEmail(principal.getName()));
        model.addAttribute("articles", recommendedArticles);
        model.addAttribute("recommended", true);
        return "articles";
    }

}
