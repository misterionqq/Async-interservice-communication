package edu.hse.sd.application.dto.enclosure;

import edu.hse.sd.domain.model.enclosure.EnclosureType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateEnclosureRequest (
        @NotNull EnclosureType type,
        @NotNull @Min(1) Double sizeSqMeters,
        @NotNull @Min(1) Integer maxCapacity
) {}