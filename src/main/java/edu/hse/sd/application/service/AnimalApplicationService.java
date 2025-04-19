package edu.hse.sd.application.service;

import edu.hse.sd.application.dto.animal.*;
import edu.hse.sd.application.exception.ResourceNotFoundException;
import edu.hse.sd.domain.model.animal.*;
import edu.hse.sd.domain.model.enclosure.Enclosure;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import edu.hse.sd.domain.repository.AnimalRepository;
import edu.hse.sd.domain.repository.EnclosureRepository;
import edu.hse.sd.domain.service.AnimalTransferService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class AnimalApplicationService {

    private final AnimalRepository animalRepository;
    private final EnclosureRepository enclosureRepository;
    private final AnimalTransferService animalTransferService;

    public AnimalApplicationService(AnimalRepository animalRepository,
                                    EnclosureRepository enclosureRepository,
                                    AnimalTransferService animalTransferService) {
        this.animalRepository = animalRepository;
        this.enclosureRepository = enclosureRepository;
        this.animalTransferService = animalTransferService;
    }

    @Transactional
    public AnimalResponse addAnimal(CreateAnimalRequest request) {
        Animal animal = new Animal(
                AnimalId.generate(),
                request.species(),
                request.name(),
                request.dateOfBirth(),
                request.gender(),
                request.favoriteFood()
        );
        animalRepository.save(animal);
        return mapToAnimalResponse(animal);
    }

    @Transactional(readOnly = true)
    public AnimalResponse getAnimalById(UUID id) {
        Animal animal = findAnimalOrFail(id);
        return mapToAnimalResponse(animal);
    }

    @Transactional(readOnly = true)
    public List<AnimalResponse> getAllAnimals() {
        return animalRepository.findAll().stream()
                .map(this::mapToAnimalResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteAnimal(UUID id) {
        Animal animal = findAnimalOrFail(id);
        if (animal.isInEnclosure()) {
            throw new IllegalStateException("Cannot delete animal " + id + " while it is still in enclosure " + animal.getCurrentEnclosureId().getId());
        }
        animalRepository.deleteById(animal.getId());
    }

    @Transactional
    public AnimalResponse moveAnimal(UUID animalId, MoveAnimalRequest request) {
        Animal animal = findAnimalOrFail(animalId);
        Enclosure newEnclosure = findEnclosureOrFail(request.newEnclosureId());

        Enclosure oldEnclosure = null;
        if (animal.getCurrentEnclosureId() != null) {
            oldEnclosure = enclosureRepository.findById(animal.getCurrentEnclosureId())
                    .orElseThrow(() -> new ResourceNotFoundException("Old Enclosure reference", "id", animal.getCurrentEnclosureId().getId()));
        }

        animalTransferService.transferAnimal(animal, oldEnclosure, newEnclosure);

        return mapToAnimalResponse(animal);
    }

    @Transactional
    public AnimalResponse healAnimal(UUID id) {
        Animal animal = findAnimalOrFail(id);
        animal.heal();

        return mapToAnimalResponse(animal);
    }

    @Transactional
    public AnimalResponse feedAnimal(UUID id) {
        Animal animal = findAnimalOrFail(id);
        animal.feed();

        return mapToAnimalResponse(animal);
    }


    private Animal findAnimalOrFail(UUID id) {
        AnimalId animalId = AnimalId.fromString(id.toString());
        return animalRepository.findById(animalId)
                .orElseThrow(() -> new ResourceNotFoundException("Animal", "id", id));
    }

    private Enclosure findEnclosureOrFail(UUID id) {
        EnclosureId enclosureId = EnclosureId.fromString(id.toString());
        return enclosureRepository.findById(enclosureId)
                .orElseThrow(() -> new ResourceNotFoundException("Enclosure", "id", id));
    }

    private AnimalResponse mapToAnimalResponse(Animal animal) {
        return new AnimalResponse(
                animal.getId().getId(),
                animal.getSpecies(),
                animal.getName(),
                animal.getDateOfBirth(),
                animal.getGender(),
                animal.getFavoriteFood(),
                animal.getStatus(),
                animal.getCurrentEnclosureId() != null ? animal.getCurrentEnclosureId().getId() : null
        );
    }
}

