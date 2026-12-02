package com.vijay.livestock.service;

import com.vijay.livestock.exception.DuplicateTagException;
import com.vijay.livestock.exception.NotFoundException;
import com.vijay.livestock.model.Animal;
import com.vijay.livestock.model.HealthRecord;
import com.vijay.livestock.repository.AnimalRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Business rules live here, so controllers stay thin. */
@Service
public class AnimalService {

    private final AnimalRepository repository;

    // Constructor injection: Spring passes in the repository for us.
    public AnimalService(AnimalRepository repository) {
        this.repository = repository;
    }

    public Animal create(Animal animal) {
        if (repository.existsByTagId(animal.getTagId())) {
            throw new DuplicateTagException(animal.getTagId());
        }
        return repository.save(animal);
    }

    public List<Animal> list(String ownerName) {
        if (ownerName == null || ownerName.isBlank()) {
            return repository.findAll();
        }
        return repository.findByOwnerNameIgnoreCase(ownerName);
    }

    public Animal get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Animal " + id + " not found"));
    }

    public Animal getByTag(String tagId) {
        return repository.findByTagId(tagId)
                .orElseThrow(() -> new NotFoundException("No animal with tagId " + tagId));
    }

    @Transactional
    public Animal update(Long id, Animal changes) {
        Animal animal = get(id);
        // Block changing the tag to one that another animal already uses.
        if (!animal.getTagId().equals(changes.getTagId()) && repository.existsByTagId(changes.getTagId())) {
            throw new DuplicateTagException(changes.getTagId());
        }
        animal.setTagId(changes.getTagId());
        animal.setSpecies(changes.getSpecies());
        animal.setBreed(changes.getBreed());
        animal.setOwnerName(changes.getOwnerName());
        animal.setDateOfBirth(changes.getDateOfBirth());
        return animal;
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    @Transactional
    public HealthRecord addHealthRecord(Long animalId, HealthRecord record) {
        Animal animal = get(animalId);
        record.setAnimal(animal);
        animal.getHealthRecords().add(record);
        repository.save(animal);
        return record;
    }

    @Transactional(readOnly = true)
    public List<HealthRecord> healthRecords(Long animalId) {
        return List.copyOf(get(animalId).getHealthRecords());
    }
}
