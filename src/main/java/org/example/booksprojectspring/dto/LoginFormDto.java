package org.example.booksprojectspring.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class LoginFormDto {
    private String email;
    private String password;
}
