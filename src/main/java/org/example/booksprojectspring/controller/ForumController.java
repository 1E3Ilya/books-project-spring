package org.example.booksprojectspring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dto.ForumCreateDto;
import org.example.booksprojectspring.service.ForumService;
import org.example.booksprojectspring.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/forums")
@RequiredArgsConstructor
public class ForumController {

    private final ForumService forumService;
    private final UserService userService;

    @GetMapping
    public String getPage(Model model) {
        model.addAttribute("forums", forumService.getAllForums());
        return "forums";
    }

    @GetMapping("/{id}")
    public String getForum(@PathVariable Long id, Model model) {

        model.addAttribute("forum", forumService.getForumById(id));
        return "forum";
    }

    @PostMapping("/{id}/message")
    public String postForumMessage(@PathVariable Long id, @RequestParam String content) {

        forumService.addMessageToForum(id, content, userService.getCurrentUser());

        return "redirect:/forums/" + id;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {

        model.addAttribute("users", userService.findAll());
        return "create-forum";
    }

    @PostMapping("/create")
    public String createForum(@ModelAttribute @Valid ForumCreateDto dto,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("users", userService.findAll());
            return "create-forum";
        }

        forumService.saveForum(dto);

        return "redirect:/forums";
    }

}
