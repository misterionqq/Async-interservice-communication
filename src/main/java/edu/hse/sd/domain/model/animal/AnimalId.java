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

    private UUID value;

    public AnimalId(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("AnimalId value cannot be null");
        }
        this.value = value;
    }

    public static AnimalId generate() {
        return new AnimalId(UUID.randomUUID());
    }

    public static AnimalId fromString(String id) {
        try {
            return new AnimalId(UUID.fromString(id));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format for AnimalId: " + id, e);
        }
    }
}
