package edu.hse.sd.domain.model.animal;

import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Getter
@EqualsAndHashCode
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AnimalId implements Serializable {
    private static final long serialVersionUID = 1L;
    private UUID id;

    public AnimalId(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("AnimalId value cannot be null");
        }
        this.id = id;
    }

    public static AnimalId generate() {
        return new AnimalId(UUID.randomUUID());
    }

    public static AnimalId fromString(String idStr) {
        try {
            return new AnimalId(UUID.fromString(idStr));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format for AnimalId: " + idStr, e);
        }
    }
}