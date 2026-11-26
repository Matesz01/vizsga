package com.vizsga.lumi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class VerifyEmailRequest {

    @NotBlank(message = "Az email megadása kötelező")
    @Email(message = "Nem érvényes email formátum")
    private String email;

    @NotBlank(message = "A kód megadása kötelező")
    @Pattern(regexp = "\\d{6}", message = "A kód 6 számjegyből áll")
    private String code;
}