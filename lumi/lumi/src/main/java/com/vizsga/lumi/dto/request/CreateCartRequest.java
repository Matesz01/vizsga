package com.vizsga.lumi.dto.request;

import com.vizsga.lumi.model.cart.TableSize;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateCartRequest {

    @NotNull(message = "A felhasználó azonosítója kötelező")
    private Integer userId;

    @NotNull(message = "Az esemény azonosítója kötelező")
    private Integer eventId;

    @Min(value = 1, message = "Legalább 1 jegyet válassz")
    @Max(value = 10, message = "Egyszerre legfeljebb 10 jegyet vásárolhatsz")
    private Integer quantity;

    private TableSize tableSize;
}