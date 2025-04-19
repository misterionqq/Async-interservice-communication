package edu.hse.sd.application.dto.animal;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record MoveAnimalRequest(
        @NotNull UUID newEnclosureId
) {}