package com.vijay.livestock.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** One animal with a unique digital tag (for example a QR or biometric id). */
@Entity
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "tagId is required")
    @Column(unique = true)
    private String tagId;

    @NotBlank(message = "species is required")
    private String species; // cow, buffalo, goat...

    private String breed;

    @NotBlank(message = "ownerName is required")
    private String ownerName;

    private LocalDate dateOfBirth;

    // One animal has many health records. Deleting the animal deletes its records.
    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HealthRecord> healthRecords = new ArrayList<>();

    public Long getId() { return id; }
    public String getTagId() { return tagId; }
    public void setTagId(String tagId) { this.tagId = tagId; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public List<HealthRecord> getHealthRecords() { return healthRecords; }
}
