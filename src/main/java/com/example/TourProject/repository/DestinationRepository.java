package com.example.TourProject.repository;

import com.example.TourProject.dmo.Destination;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface DestinationRepository extends CrudRepository<Destination,Long> {
    @Query("""
            SELECT d FROM Destination d
            WHERE (:category IS NULL OR :category = '' OR LOWER(d.category) = LOWER(:category))
              AND (:state IS NULL OR :state = '' OR LOWER(d.state) = LOWER(:state))
            """)
    List<Destination> findByCategoryOrState(@Param("category") String category,
                                            @Param("state") String State);

}
