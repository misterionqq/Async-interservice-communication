package edu.hse.sd.application.dto.feeding;

import edu.hse.sd.domain.model.feeding.ScheduleStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record FeedingScheduleResponse (
        UUID id,
        UUID animalId,
        LocalDateTime feedingTime,
        String foodType,
        ScheduleStatus status
) {}