package com.vizsga.lumi.model.event;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "\"date\"", nullable = false)
    private LocalDateTime eventDate;

    @Column(name = "\"start\"", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "\"end\"", nullable = false)
    private LocalDateTime endTime;

    @Column(name = "location", nullable = false)
    private String location;

    @Column(name = "category", nullable = false)
    private String category;

    @Column(name = "price", nullable = false)
    private Integer price;

    @Column(name = "\"table\"", nullable = false, columnDefinition = "TINYINT")
    private Boolean hasTable;

    @Column(name = "max_capacity", nullable = false)
    private Integer maxCapacity;

    @Column(name = "capacity_left", nullable = false)
    private Integer capacityLeft;

    @Column(name = "img_url", nullable = false)
    private String imgUrl;

    @Column(name = "age", nullable = false)
    private LocalDateTime age;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    private EventGender gender;

    @Column(name = "extra", nullable = false, columnDefinition = "TEXT")
    private String extra;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at", insertable = false)
    private LocalDateTime deletedAt;

    @Column(name = "is_deleted", columnDefinition = "TINYINT")
    private Boolean isDeleted;
}