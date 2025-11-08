package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequiredArgsConstructor
@RequestMapping("/login")
public class LoginController {

    private final AuthService authService;

    @GetMapping
    public String login(@RequestParam(value = "error", required = false) String error, @RequestParam(value = "logout", required = false) String logout, Model model) {

        if (logout != null) {
            model.addAttribute("message", "Вы успешно вышли из системы!");
        }

        else if (error != null) {
            String errorMessage = switch (error) {
                case "incorrect" -> "Неверный пароль!";
                case "locked" -> "Аккаунт заблокирован!";
                default -> "Ошибка авторизации!";
            };
            model.addAttribute("error", errorMessage);
        }
        return "login";
    }



}
