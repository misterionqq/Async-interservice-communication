package edu.hse.sd.domain.model.feeding;

import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Getter
@EqualsAndHashCode
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FeedingScheduleId implements Serializable {
    private static final long serialVersionUID = 1L;
    private UUID id;

    public FeedingScheduleId(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("FeedingScheduleId value cannot be null");
        }
        this.id = id;
    }

    public static FeedingScheduleId generate() {
        return new FeedingScheduleId(UUID.randomUUID());
    }

    public static FeedingScheduleId fromString(String idStr) {
        try {
            return new FeedingScheduleId(UUID.fromString(idStr));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format for FeedingScheduleId: " + idStr, e);
        }
    }
}