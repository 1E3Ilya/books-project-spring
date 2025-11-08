package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dictionary.BookGenre;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;

    @GetMapping()
    public String getProfilePage(Model model) {
        model.addAttribute("genres", BookGenre.values());
        model.addAttribute("user", userService.getCurrentUser());
        return "profile";
    }

    @PostMapping("/edit")
    public String updateProfile(
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("aboutMe") String aboutMe,
            @RequestParam(value = "avatar", required = false) MultipartFile avatarFile,
            RedirectAttributes redirectAttributes
    ) {
        try {
            System.out.println("Получен файл: " + avatarFile);
            System.out.println("Имя файла: " + avatarFile.getOriginalFilename());
            System.out.println("Размер файла: " + avatarFile.getSize());

            User currentUser = userService.getCurrentUser();

            currentUser.setFirstName(firstName);
            currentUser.setLastName(lastName);
            currentUser.setAboutMe(aboutMe);

            if (avatarFile != null && !avatarFile.isEmpty()) {
                String filename = UUID.randomUUID() + "_" + avatarFile.getOriginalFilename();

                String uploadDir = "/src/main/resources/static/images";
                Path uploadPath = Paths.get(uploadDir);

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Path filePath = uploadPath.resolve(filename);

                avatarFile.transferTo(filePath.toFile());

                currentUser.setAvatarUrl("/src/main/resources/static/images/" + filename);
            }


            userService.updateUser(currentUser);

            redirectAttributes.addFlashAttribute("success", "Профиль успешно обновлен!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Ошибка обновления профиля");
        }

        return "redirect:/profile";
    }

}
