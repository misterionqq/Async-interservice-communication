package edu.hse.sd.domain.event;

import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import org.springframework.lang.Nullable;


@Getter
public class AnimalMovedEvent extends ApplicationEvent {

    private final AnimalId animalId;
    @Nullable
    private final EnclosureId oldEnclosureId;
    private final EnclosureId newEnclosureId;

    public AnimalMovedEvent(Object source, AnimalId animalId, @Nullable EnclosureId oldEnclosureId, EnclosureId newEnclosureId) {
        super(source);
        this.animalId = animalId;
        this.oldEnclosureId = oldEnclosureId;
        this.newEnclosureId = newEnclosureId;
    }
}