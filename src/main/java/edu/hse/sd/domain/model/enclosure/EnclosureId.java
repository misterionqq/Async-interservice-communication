package edu.hse.sd.domain.model.enclosure;

import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;
import java.util.UUID;


@Embeddable
@Getter
@EqualsAndHashCode
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EnclosureId implements Serializable {

    private static final long serialVersionUID = 1L;

    private UUID value;

    public EnclosureId(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("EnclosureId value cannot be null");
        }
        this.value = value;
    }

    public static EnclosureId generate() {
        return new EnclosureId(UUID.randomUUID());
    }

    public static EnclosureId fromString(String id) {
        try {
            return new EnclosureId(UUID.fromString(id));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format for EnclosureId: " + id, e);
        }
    }
}