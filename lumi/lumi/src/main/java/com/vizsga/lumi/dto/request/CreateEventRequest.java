package com.vizsga.lumi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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

    @NotNull(message = "A kategória megadása kötelező")
    private Integer categoryId;

    @NotBlank(message = "A cím megadása kötelező")
    @Size(max = 150)
    private String title;

    @Size(max = 150)
    private String subtitle;

    @Size(max = 200)
    private String location;

    private String description;

    @NotNull(message = "A kezdő időpont megadása kötelező")
    private LocalDateTime dateStart;

    private LocalDateTime dateEnd;

    @Size(max = 255)
    private String imgUrl;

    private Boolean isFeatured;
}