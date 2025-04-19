package edu.hse.sd.domain.event;

import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.feeding.FeedingScheduleId;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;


@Getter
public class FeedingTimeEvent extends ApplicationEvent {

    private final FeedingScheduleId scheduleId;
    private final AnimalId animalId;
    private final LocalDateTime scheduledTime;

    public FeedingTimeEvent(Object source, FeedingScheduleId scheduleId, AnimalId animalId, LocalDateTime scheduledTime) {
        super(source);
        this.scheduleId = scheduleId;
        this.animalId = animalId;
        this.scheduledTime = scheduledTime;
    }
}