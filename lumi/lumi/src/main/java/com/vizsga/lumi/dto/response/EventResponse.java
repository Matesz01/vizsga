package com.vizsga.lumi.dto.response;

import com.vizsga.lumi.model.event.EventGender;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class EventResponse {
    private Integer id;
    private String name;
    private String description;
    private LocalDateTime eventDate;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String location;
    private String category;
    private Integer price;
    private Boolean hasTable;
    private Integer maxCapacity;
    private Integer capacityLeft;
    private String imgUrl;
    private LocalDateTime age;
    private EventGender gender;
    private String extra;
}