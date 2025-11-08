package org.example.booksprojectspring.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ForumCreateDto {

    @NotBlank(message = "Название не должно быть пустым")
    private String title;
}