package edu.hse.sd.application.service;

import edu.hse.sd.application.dto.animal.AnimalResponse;
import edu.hse.sd.application.dto.enclosure.CreateEnclosureRequest;
import edu.hse.sd.application.dto.enclosure.EnclosureResponse;
import edu.hse.sd.application.exception.ResourceNotFoundException;
import edu.hse.sd.domain.model.animal.Animal;
import edu.hse.sd.domain.model.enclosure.Enclosure;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import edu.hse.sd.domain.repository.AnimalRepository;
import edu.hse.sd.domain.repository.EnclosureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class EnclosureApplicationService {

    private final EnclosureRepository enclosureRepository;
    private final AnimalRepository animalRepository;
    public EnclosureApplicationService(EnclosureRepository enclosureRepository, AnimalRepository animalRepository) {
        this.enclosureRepository = enclosureRepository;
        this.animalRepository = animalRepository;
    }

    @Transactional
    public EnclosureResponse addEnclosure(CreateEnclosureRequest request) {
        Enclosure enclosure = new Enclosure(
                EnclosureId.generate(),
                request.type(),
                request.sizeSqMeters(),
                request.maxCapacity()
        );
        enclosureRepository.save(enclosure);
        return mapToEnclosureResponse(enclosure);
    }

    @Transactional(readOnly = true)
    public EnclosureResponse getEnclosureById(UUID id) {
        Enclosure enclosure = findEnclosureOrFail(id);
        return mapToEnclosureResponse(enclosure);
    }

    @Transactional(readOnly = true)
    public List<EnclosureResponse> getAllEnclosures() {
        return enclosureRepository.findAll().stream()
                .map(this::mapToEnclosureResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteEnclosure(UUID id) {
        Enclosure enclosure = findEnclosureOrFail(id);
        if (!enclosure.isEmpty()) {
            throw new IllegalStateException("Cannot delete enclosure " + id + " because it still contains animals (Current occupancy: " + enclosure.getCurrentOccupancy() + ")");
        }
        enclosureRepository.deleteById(enclosure.getId());
    }

    @Transactional
    public void cleanEnclosure(UUID id) {
        Enclosure enclosure = findEnclosureOrFail(id);
        enclosure.clean();
    }


    @Transactional(readOnly = true)
    public List<AnimalResponse> getAnimalsInEnclosure(UUID enclosureId) {
        Enclosure enclosure = findEnclosureOrFail(enclosureId);
        List<Animal> animals = animalRepository.findByEnclosureId(enclosure.getId());
        return animals.stream()
                .map(this::mapToAnimalResponse)
                .collect(Collectors.toList());
    }

    private Enclosure findEnclosureOrFail(UUID id) {
        EnclosureId enclosureId = EnclosureId.fromString(id.toString());
        return enclosureRepository.findById(enclosureId)
                .orElseThrow(() -> new ResourceNotFoundException("Enclosure", "id", id));
    }

    private EnclosureResponse mapToEnclosureResponse(Enclosure enclosure) {
        return new EnclosureResponse(
                enclosure.getId().getId(),
                enclosure.getType(),
                enclosure.getSizeSqMeters(),
                enclosure.getMaxCapacity(),
                enclosure.getCurrentOccupancy()
        );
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

