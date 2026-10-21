package com.vizsga.lumi.dto.request;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class CreateUserRequest {
    @NotBlank(message = "A keresztnév megadása kötelező")
    @Size(max = 100)
    private  String firstName;

    @NotBlank(message = "A vezetéknév megadása kötelező")
    @Size(max = 100)
    private  String lastName;

    @NotBlank(message = "Az email megadása kötelező")
    @Email(message = "Nem érvvényes email formátum")
    private  String email;

    @NotBlank(message = "A jelszó megadása kötelező")
    @Size(min = 6, message = "A jelszó minimum 6 karakter legyen")
    private  String password;
}

