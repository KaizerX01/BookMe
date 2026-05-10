package com.listes.bookme.auth.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email should be valid")
    private String email;


    @NotBlank(message = "Password must not be blank")
    @Min(value = 6, message = "Password must be at least 6 characters long")
    private String password;
}