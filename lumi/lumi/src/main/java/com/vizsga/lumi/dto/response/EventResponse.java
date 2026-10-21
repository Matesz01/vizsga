package com.vizsga.lumi.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventResponse {
    private Integer id;
    private Integer categoryId;
    private String categoryName;
    private String title;
    private String subtitle;
    private String location;
    private String description;
    private LocalDateTime dateStart;
    private LocalDateTime dateEnd;
    private String imgUrl;
    private Boolean isFeatured;
}