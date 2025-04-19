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

    private UUID value;

    public FeedingScheduleId(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("FeedingScheduleId value cannot be null");
        }
        this.value = value;
    }

    public static FeedingScheduleId generate() {
        return new FeedingScheduleId(UUID.randomUUID());
    }

    public static FeedingScheduleId fromString(String id) {
        try {
            return new FeedingScheduleId(UUID.fromString(id));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format for FeedingScheduleId: " + id, e);
        }
    }
}

