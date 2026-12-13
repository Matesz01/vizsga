package com.vizsga.lumi.model.cart;

import com.vizsga.lumi.model.event.Event;
import com.vizsga.lumi.model.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "cart")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "events_id", nullable = false)
    private Event event;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "tables", nullable = false, columnDefinition = "TINYINT")
    private Boolean tableSelected;

    @Enumerated(EnumType.STRING)
    @Column(name = "table_reservations", nullable = false)
    private TableSize tableSize;

    @Column(name = "is_reserved", nullable = false, columnDefinition = "TINYINT")
    private Boolean isReserved;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at", insertable = false)
    private LocalDateTime deletedAt;

    @Column(name = "is_deleted", nullable = false, columnDefinition = "TINYINT")
    private Boolean isDeleted;
}