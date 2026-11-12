package com.example.TourProject.repository;

import com.example.TourProject.dmo.Destination;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DestinationRepository extends CrudRepository<Destination,Long> {

    List<Destination> findByCategory(String category);
    List<Destination> findByName(String name);
    List<Destination> findByState(String state);
    // to check data existence
    boolean existsByName(String name);

}
