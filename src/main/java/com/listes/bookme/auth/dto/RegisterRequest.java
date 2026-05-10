package com.listes.bookme.auth.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Username must not be blank")
    private String Username;


    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email should be valid")
    private String email;


    @Min(value = 6, message = "Password must be at least 6 characters long")
    @NotBlank(message = "Password must not be blank")
    private String password;
}
