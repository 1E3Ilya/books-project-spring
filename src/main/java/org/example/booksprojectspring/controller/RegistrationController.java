package org.example.booksprojectspring.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dto.RegistrationFormDto;
import org.example.booksprojectspring.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/registration")
public class RegistrationController {

    private final AuthService authService;

    @GetMapping
    public String getPage(Model model) {
        model.addAttribute("registrationFormDto", new RegistrationFormDto());
        return "registration";
    }

    @PostMapping
    public String registerUser(@ModelAttribute("registrationForm") RegistrationFormDto registrationFormDto, BindingResult bindingResult, HttpServletRequest request) {
        if (bindingResult.hasErrors()) {
            return "registration";
        }

        authService.register(registrationFormDto);

        return "redirect:/login";
    }
}
