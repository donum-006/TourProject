package com.example.TourProject.security.repository;

import com.example.TourProject.security.dmo.Users;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<Users,Long> {
    Optional<Users> findByUsername(String username);
    boolean existsByUsername(String username);
}
