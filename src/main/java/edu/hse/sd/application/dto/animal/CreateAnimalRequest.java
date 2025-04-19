package edu.hse.sd.application.dto.animal;

import edu.hse.sd.domain.model.animal.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateAnimalRequest(
        @NotBlank @Size(max = 100) String species,
        @NotBlank @Size(max = 100) String name,
        @NotNull @PastOrPresent LocalDate dateOfBirth,
        @NotNull Gender gender,
        @Size(max = 255) String favoriteFood
) {}
