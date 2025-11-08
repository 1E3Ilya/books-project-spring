package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/adminka")
public class AdminPageController {

    private final UserService userService;

    @GetMapping
    public String getPage(Model model) {

        model.addAttribute("user", userService.getCurrentUser());

        model.addAttribute("users", userService.findAll());

        return "admin_page";
    }

    @PostMapping("/change-user-status/{id}")
    public String blockUser(@PathVariable Long id) {

        userService.changeUserStatus(id);

        return "redirect:/adminka";

    }
}
