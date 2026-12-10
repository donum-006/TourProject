package com.example.TourProject.rating.repository;

import com.example.TourProject.rating.dmo.DestinationRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DestinationRatingRepository extends JpaRepository<DestinationRating, Long> {

    Optional<DestinationRating> findByDestinationIdAndUserId(Long destinationId, Long userId);

    List<DestinationRating> findByDestinationIdOrderByUpdatedAtDesc(Long destinationId);

    @Query("SELECT COALESCE(AVG(r.stars), 0.0) FROM DestinationRating r WHERE r.destinationId = :destinationId")
    Double findAverageStars(@Param("destinationId") Long destinationId);

    @Query("SELECT COUNT(r) FROM DestinationRating r WHERE r.destinationId = :destinationId")
    long countByDestination(@Param("destinationId") Long destinationId);
}