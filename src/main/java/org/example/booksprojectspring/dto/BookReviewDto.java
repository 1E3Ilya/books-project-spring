package org.example.booksprojectspring.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookReviewDto {

    @NotBlank
    private String text;
}
