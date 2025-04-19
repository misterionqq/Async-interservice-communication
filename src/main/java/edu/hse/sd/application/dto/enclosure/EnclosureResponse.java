package edu.hse.sd.application.dto.enclosure;

import edu.hse.sd.domain.model.enclosure.EnclosureType;

import java.util.UUID;

public record EnclosureResponse (
        UUID id,
        EnclosureType type,
        double sizeSqMeters,
        int maxCapacity,
        int currentOccupancy
) {}