package com.example.TourProject.tour_planner.repository;

import com.example.TourProject.tour_planner.dmo.SavedTour;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SavedTourRepository extends JpaRepository<SavedTour,Long> {
    @EntityGraph(attributePaths = {"destination"})
    List<SavedTour> findAllByUser_UsernameOrderByCreatedAtDesc(String username);
    Optional<SavedTour> findByIdAndUser_Username(Long id, String username);
    boolean existsByUser_IdAndDestination_Id(Long userId, Long destinationId);
    @EntityGraph(attributePaths = {"destination"})
    @Query("""
            SELECT st FROM SavedTour st
            WHERE st.user.username = :username
              AND (:query IS NULL OR :query = '' OR
                   LOWER(st.destination.name) LIKE LOWER(CONCAT('%', :query, '%')) OR
                   LOWER(st.destination.category) LIKE LOWER(CONCAT('%', :category, '%')) OR
                   LOWER(st.destination.state) LIKE LOWER(CONCAT('%', :query, '%')) OR
                   LOWER(COALESCE(st.notes, '')) LIKE LOWER(CONCAT('%', :query, '%')))
              AND (:category IS NULL OR :category = '' OR LOWER(st.destination.category) = LOWER(:category))
              AND (:state IS NULL OR :state = '' OR LOWER(st.destination.state) = LOWER(:state))
            ORDER BY st.createdAt DESC
            """)
    List<SavedTour> searchSavedTours(
            @Param("username") String username,
            @Param("query") String query,
            @Param("category") String category,
            @Param("state") String state
    );
}
