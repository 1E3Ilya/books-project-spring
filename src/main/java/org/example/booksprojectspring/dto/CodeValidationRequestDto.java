package org.example.booksprojectspring.dto;

import lombok.Data;

@Data
public class CodeValidationRequestDto {
    private String email;
    private String code;
}
