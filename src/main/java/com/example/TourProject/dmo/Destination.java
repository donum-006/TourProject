package com.example.TourProject.dmo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "list_place")
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Destination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "state")
    private String state;

    @Column(name = "nearby_city")
    private String nearbyCity;

    @Column(name = "distance_from_addis")
    private double distanceFromAddis;

    @Column(name = "average_temp")
    private String averageTemp;

    private String category;

    @Column(columnDefinition = "TEXT")
    private String description;
}
