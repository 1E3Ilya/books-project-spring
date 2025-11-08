package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.service.PasswordResetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class PasswordResetController {
    private final PasswordResetService passwordResetService;

    @GetMapping("/forgot-password")
    public String showForgotPasswordForm(Model model) {
        return "forgot-form";
    }

    @PostMapping("/forgot-password")
    public String processForgotPassword(
            @RequestParam String email,
            RedirectAttributes redirectAttributes){

        passwordResetService.sendResetCodeToEmail(email);
        redirectAttributes.addFlashAttribute("message", "Код отправлен на " + email);
        return "redirect:/auth/enter-code?email=" + email;
    }

    @GetMapping("/enter-code")
    public String showEnterCodeForm(@RequestParam String email, Model model) {
        model.addAttribute("email", email);
        return "enter-code-form";
    }

    @PostMapping("/validate-code")
    public String validateCode(
            @RequestParam String email,
            @RequestParam String code,
            RedirectAttributes redirectAttributes) {

        boolean isValid = passwordResetService.validateResetCode(email, code);

        if (isValid) {
            String token = passwordResetService.generatePasswordResetToken(email);
            return "redirect:/auth/reset-password?token=" + token;
        }

        redirectAttributes.addFlashAttribute("error", "Неверный код");
        return "redirect:/auth/enter-code?email=" + email;
    }

    @GetMapping("/reset-password")
    public String showResetPasswordForm(@RequestParam String token, Model model) {
        model.addAttribute("token", token);
        return "reset-password-form";
    }

    @PostMapping("/reset-password")
    public String processResetPassword(
            @RequestParam String token,
            @RequestParam String newPassword,
            RedirectAttributes redirectAttributes) {

        boolean success = passwordResetService.resetPassword(token, newPassword);

        if (success) {
            redirectAttributes.addFlashAttribute("message", "Пароль успешно изменен");
            return "redirect:/login";
        }

        redirectAttributes.addFlashAttribute("error", "Ошибка смены пароля");
        return "redirect:/auth/reset-password?token=" + token;
    }
}
