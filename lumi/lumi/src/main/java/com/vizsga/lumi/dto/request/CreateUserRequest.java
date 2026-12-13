package com.vizsga.lumi.dto.request;

import com.vizsga.lumi.model.user.Gender;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequest {

    @NotBlank(message = "A keresztnév megadása kötelező")
    @Size(max = 50, message = "A keresztnév legfeljebb 50 karakter lehet")
    private String firstName;

    @NotBlank(message = "A vezetéknév megadása kötelező")
    @Size(max = 50, message = "A vezetéknév legfeljebb 50 karakter lehet")
    private String lastName;

    @NotBlank(message = "Az email megadása kötelező")
    @Email(message = "Nem érvényes email formátum")
    @Size(max = 254, message = "Az email legfeljebb 254 karakter lehet")
    private String email;

    @NotBlank(message = "A felhasználónév megadása kötelező")
    @Size(min = 3, max = 50, message = "A felhasználónév 3-50 karakter legyen")
    @Pattern(regexp = "^[^@\\s]+$", message = "A felhasználónév nem tartalmazhat @ jelet és szóközt")
    private String username;

    @NotBlank(message = "A telefonszám megadása kötelező")
    @Size(max = 12, message = "A telefonszám legfeljebb 12 karakter lehet")
    private String phoneNumber;

    @NotNull(message = "A születési dátum megadása kötelező")
    @Past(message = "A születési dátum a múltban legyen")
    private LocalDate bornDate;

    @NotNull(message = "A nem megadása kötelező")
    private Gender gender;

    @NotBlank(message = "A jelszó megadása kötelező")
    @Size(min = 6, max = 72, message = "A jelszó 6-72 karakter legyen")
    private String password;
}