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
    private UUID id;

    public EnclosureId(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("EnclosureId value cannot be null");
        }
        this.id = id;
    }

    public static EnclosureId generate() {
        return new EnclosureId(UUID.randomUUID());
    }

    public static EnclosureId fromString(String idStr) {
        try {
            return new EnclosureId(UUID.fromString(idStr));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format for EnclosureId: " + idStr, e);
        }
    }
}