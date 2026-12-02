package com.vijay.livestock.repository;

import com.vijay.livestock.model.Animal;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

// Spring Data generates the SQL for these methods from their names.
public interface AnimalRepository extends JpaRepository<Animal, Long> {
    Optional<Animal> findByTagId(String tagId);
    boolean existsByTagId(String tagId);
    List<Animal> findByOwnerNameIgnoreCase(String ownerName);
}
