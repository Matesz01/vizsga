package com.vizsga.lumi.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "event_categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class EventCategories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false,length = 100)
    private String name ;
    @Column(name = "updated_at", insertable = false)
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at", insertable = false )
    private LocalDateTime deletedAt;

    @Column(name = "is_deleted",  columnDefinition = "TINYINT")
    private Boolean isDeleted;
}
