package com.example.TourProject.tour_planner.dmo;

import com.example.TourProject.dmo.Destination;
import com.example.TourProject.security.dmo.Users;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "saved_tours")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class SavedTour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "user_id",nullable = false)
    private Users user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id",nullable = false)
    private Destination destination;

    @Column(name = "planned_date")
    private LocalDate plannedDate;

    @Column(name = "notes",length = 500)
    private String notes;

    @Column(name = "created_at")
    private Instant createdAt;

    @PrePersist
    protected void createdOn() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
