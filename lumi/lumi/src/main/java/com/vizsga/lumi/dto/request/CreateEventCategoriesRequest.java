package com.vizsga.lumi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateEventCategoriesRequest {
    @NotBlank(message = "A kategória megadásakötelező")
    @Size(max = 100)
    private  String name;
}
