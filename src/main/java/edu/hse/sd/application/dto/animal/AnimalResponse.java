package edu.hse.sd.application.dto.animal;

import edu.hse.sd.domain.model.animal.AnimalStatus;
import edu.hse.sd.domain.model.animal.Gender;

import java.time.LocalDate;
import java.util.UUID;

public record AnimalResponse(
        UUID id,
        String species,
        String name,
        LocalDate dateOfBirth,
        Gender gender,
        String favoriteFood,
        AnimalStatus status,
        UUID enclosureId
) {}
