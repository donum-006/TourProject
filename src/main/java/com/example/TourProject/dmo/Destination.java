package com.example.TourProject.dmo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "destinations")
@Getter
@Setter
@ToString
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank(message = "Name of destination cannot be blank")
    @Size(max = 120, message = "Name cannot exceed 120 characters")
    @Column(name = "name", length = 120, nullable = false)
    private String name;

    @NotBlank(message = "State of destination cannot be blank")
    @Size(max = 120, message = "State cannot exceed 120 characters")
    @Column(name = "state", length = 120, nullable = false)
    private String state;

    @Size(max = 255, message = "Nearby cities cannot exceed 255 characters")
    @Column(name = "nearby_cities", length = 255)
    private String nearbyCities;

    @Positive(message = "Distance must be positive")
    @Column(name = "distance_from_addis", precision = 8, scale = 2)
    private BigDecimal distanceFromAddis;

    @Size(max = 60, message = "Average temperature cannot exceed 60 characters")
    @Column(name = "average_temp", length = 60)
    private String averageTemp;

    @Positive(message = "Cost must be positive")
    @Column(name = "estimated_cost", precision = 12, scale = 2)
    private BigDecimal estimatedCost;

    @Size(max = 80, message = "Category cannot exceed 80 characters")
    @Column(name = "category", length = 80)
    private String category;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    public Destination(Long id, String name, String state, String nearbyCities,
                       BigDecimal distanceFromAddis, String averageTemp,
                       BigDecimal estimatedCost, String category, String description) {
        this.id = id;
        setName(name);
        setState(state);
        this.nearbyCities = nearbyCities;
        setDistanceFromAddis(distanceFromAddis);
        this.averageTemp = averageTemp;
        setEstimatedCost(estimatedCost);
        this.category = category;
        this.description = description;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name of destination cannot be blank");
        }
        this.name = name.trim();
    }

    public void setState(String state) {
        if (state == null || state.isBlank()) {
            throw new IllegalArgumentException("State of destination cannot be blank");
        }
        this.state = state.trim();
    }

    public void setDistanceFromAddis(BigDecimal distanceFromAddis) {
        if (distanceFromAddis != null && distanceFromAddis.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Distance must be positive");
        }
        this.distanceFromAddis = distanceFromAddis;
    }

    public void setEstimatedCost(BigDecimal estimatedCost) {
        if (estimatedCost != null && estimatedCost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Cost must be positive");
        }
        this.estimatedCost = estimatedCost;
    }

    @PrePersist
    @PreUpdate
    private void validateInvariants() {
        if (name == null || name.isBlank()) {
            throw new IllegalStateException("Destination name is required before persistence");
        }
        if (state == null || state.isBlank()) {
            throw new IllegalStateException("Destination state is required before persistence");
        }
    }
}