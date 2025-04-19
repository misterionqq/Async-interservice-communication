package edu.hse.sd.application.dto.feeding;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateFeedingScheduleRequest (
        @NotNull UUID animalId,
        @NotNull @FutureOrPresent LocalDateTime feedingTime,
        @NotBlank @Size(max = 200) String foodType
) {}