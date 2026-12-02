package com.vijay.livestock.controller;

import com.vijay.livestock.model.Animal;
import com.vijay.livestock.model.HealthRecord;
import com.vijay.livestock.service.AnimalService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/animals")
public class AnimalController {

    private final AnimalService service;

    public AnimalController(AnimalService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Animal create(@Valid @RequestBody Animal animal) {
        return service.create(animal);
    }

    // GET /api/animals            -> all animals
    // GET /api/animals?owner=Ravi -> only Ravi's animals
    @GetMapping
    public List<Animal> list(@RequestParam(required = false) String owner) {
        return service.list(owner);
    }

    @GetMapping("/{id}")
    public Animal get(@PathVariable Long id) {
        return service.get(id);
    }

    // Look an animal up by its scanned tag.
    @GetMapping("/tag/{tagId}")
    public Animal getByTag(@PathVariable String tagId) {
        return service.getByTag(tagId);
    }

    @PutMapping("/{id}")
    public Animal update(@PathVariable Long id, @Valid @RequestBody Animal animal) {
        return service.update(id, animal);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PostMapping("/{id}/health-records")
    @ResponseStatus(HttpStatus.CREATED)
    public HealthRecord addHealthRecord(@PathVariable Long id, @Valid @RequestBody HealthRecord record) {
        return service.addHealthRecord(id, record);
    }

    @GetMapping("/{id}/health-records")
    public List<HealthRecord> healthRecords(@PathVariable Long id) {
        return service.healthRecords(id);
    }
}
