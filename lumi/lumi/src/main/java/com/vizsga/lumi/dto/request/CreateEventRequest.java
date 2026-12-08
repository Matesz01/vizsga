package com.vizsga.lumi.dto.request;

import com.vizsga.lumi.model.EventGender;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateEventRequest {

    @NotBlank(message = "Az esemény nevének megadása kötelező")
    @Size(max = 50, message = "Az esemény neve legfeljebb 50 karakter lehet")
    private String name;

    @NotBlank(message = "A leírás megadása kötelező")
    private String description;

    @NotNull(message = "Az esemény dátumának megadása kötelező")
    private LocalDateTime eventDate;

    @NotNull(message = "A kezdés időpontjának megadása kötelező")
    @Future(message = "A kezdésnek a jövőben kell lennie")
    private LocalDateTime startTime;

    @NotNull(message = "A befejezés időpontjának megadása kötelező")
    private LocalDateTime endTime;

    @NotBlank(message = "A helyszín megadása kötelező")
    @Size(max = 255, message = "A helyszín legfeljebb 255 karakter lehet")
    private String location;

    @NotBlank(message = "A kategória megadása kötelező")
    @Size(max = 255, message = "A kategória legfeljebb 255 karakter lehet")
    private String category;

    @NotNull(message = "Az ár megadása kötelező")
    @PositiveOrZero(message = "Az ár nem lehet negatív")
    private Integer price;

    private Boolean hasTable;   // nem kötelező, alapértelmezés: false

    @NotNull(message = "A maximális létszám megadása kötelező")
    @Positive(message = "A maximális létszám legalább 1 legyen")
    private Integer maxCapacity;

    @Size(max = 255, message = "A kép elérési útja legfeljebb 255 karakter lehet")
    private String imgUrl;      // nem kötelező, alapértelmezés: default-event.png

    @NotNull(message = "Az életkori korlát megadása kötelező")
    private LocalDateTime age;

    @NotNull(message = "A nem megadása kötelező")
    private EventGender gender;

    private String extra;       // nem kötelező
}