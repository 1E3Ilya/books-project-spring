package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class WelcomeController {

    private final UserService userService;

    @GetMapping
    public String welcome(Model model) {
        return "welcome_page";
    }
}
