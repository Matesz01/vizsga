package com.vizsga.lumi.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class EventCategoryResponse {
    private  Integer id;
    private String name;
}
