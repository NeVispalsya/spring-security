package com.example.App.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Valid
public record UserRegistrationDto(
        @NotBlank
        String name ,
        @NotBlank
        @Email
        String email ,
        @Size(min = 10, max = 13, message = "Телефон должен содержать от 10 до 13 символов")
        String phone,
        @NotBlank
        String password
) {

}
