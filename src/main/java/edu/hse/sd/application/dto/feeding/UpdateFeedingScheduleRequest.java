package edu.hse.sd.application.dto.feeding;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record UpdateFeedingScheduleRequest (
        @NotNull @FutureOrPresent LocalDateTime newFeedingTime,
        @NotBlank @Size(max = 200) String newFoodType
) {}