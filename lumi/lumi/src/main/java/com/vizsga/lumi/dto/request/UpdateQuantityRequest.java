package com.vizsga.lumi.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UpdateQuantityRequest {

    @NotNull(message = "A darabszám megadása kötelező")
    @Min(value = 1, message = "Legalább 1 jegyet válassz")
    @Max(value = 10, message = "Egyszerre legfeljebb 10 jegyet vásárolhatsz")
    private Integer quantity;
}