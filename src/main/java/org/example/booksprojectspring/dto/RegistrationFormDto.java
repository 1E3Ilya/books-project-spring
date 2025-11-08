package org.example.booksprojectspring.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class RegistrationFormDto {

    private String firstName;
    private String secondName;
    private String email;
    private String password;

}