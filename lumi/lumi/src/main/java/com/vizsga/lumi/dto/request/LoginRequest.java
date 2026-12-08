package com.vizsga.lumi.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @NotBlank(message = "A felhasználónév vagy email megadása kötelező")
    private String identifier;

    @NotBlank(message = "A jelszó megadása kötelező")
    private String password;
}