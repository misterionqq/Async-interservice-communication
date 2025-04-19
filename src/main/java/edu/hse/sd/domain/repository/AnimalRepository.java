package edu.hse.sd.domain.repository;

import edu.hse.sd.domain.model.animal.Animal;
import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.animal.AnimalStatus;
import edu.hse.sd.domain.model.enclosure.EnclosureId;

import java.util.List;
import java.util.Optional;


public interface AnimalRepository {
    Optional<Animal> findById(AnimalId id);

    void save(Animal animal);
    void deleteById(AnimalId id);

    List<Animal> findAll();
    long count();

    List<Animal> findByEnclosureId(EnclosureId enclosureId);
    List<Animal> findByStatus(AnimalStatus status);
}