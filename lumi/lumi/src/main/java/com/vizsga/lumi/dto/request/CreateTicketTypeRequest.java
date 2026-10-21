package com.vizsga.lumi.dto.request;

import com.vizsga.lumi.model.TicketKind;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class CreateTicketTypeRequest {

    @NotNull(message = "Az esemény megadása kötelező")
    private Integer eventId;

    @NotNull(message = "A jegytípus megadása kötelező")
    private TicketKind type;

    @NotNull(message = "Az ár megadása kötelező")
    @DecimalMin(value = "0.00", message = "Az ár nem lehet negatív")
    @Digits(integer = 8, fraction = 2, message = "Az ár legfeljebb 2 tizedesjegyet tartalmazhat")
    private BigDecimal price;

    @NotNull(message = "A készlet megadása kötelező")
    @Min(value = 0, message = "A készlet nem lehet negatív")
    private Integer stock;
}