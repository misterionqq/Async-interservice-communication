package edu.hse.sd.domain.service;

import edu.hse.sd.domain.model.animal.AnimalStatus;
import edu.hse.sd.domain.repository.AnimalRepository;
import edu.hse.sd.domain.repository.EnclosureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class ZooStatisticsService {

    private final AnimalRepository animalRepository;
    private final EnclosureRepository enclosureRepository;

    public ZooStatisticsService(AnimalRepository animalRepository, EnclosureRepository enclosureRepository) {
        this.animalRepository = animalRepository;
        this.enclosureRepository = enclosureRepository;
    }

    @Transactional(readOnly = true)
    public long getTotalAnimals() {
        return animalRepository.count();
    }

    @Transactional(readOnly = true)
    public long getTotalEnclosures() {
        return enclosureRepository.count();
    }

    @Transactional(readOnly = true)
    public long getFreeEnclosuresCount() {
        return enclosureRepository.findAll().stream()
                .filter(enclosure -> !enclosure.isFull())
                .count();
    }

    @Transactional(readOnly = true)
    public long getOccupiedEnclosuresCount() {
        return enclosureRepository.findAll().stream()
                .filter(enclosure -> !enclosure.isEmpty())
                .count();
    }

    @Transactional(readOnly = true)
    public long countAnimalsByStatus(AnimalStatus status) {
        return animalRepository.findByStatus(status).size();
    }
}