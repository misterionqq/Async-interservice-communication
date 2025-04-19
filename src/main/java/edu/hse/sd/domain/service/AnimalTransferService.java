package edu.hse.sd.domain.service;

import edu.hse.sd.domain.event.AnimalMovedEvent;
import edu.hse.sd.domain.model.animal.Animal;
import edu.hse.sd.domain.model.enclosure.Enclosure;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class AnimalTransferService {

    private final ApplicationEventPublisher eventPublisher;

    public AnimalTransferService(@Nullable ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public void transferAnimal(Animal animal, @Nullable Enclosure oldEnclosure, Enclosure newEnclosure) {
        Objects.requireNonNull(animal, "Animal cannot be null for transfer.");
        Objects.requireNonNull(newEnclosure, "New Enclosure cannot be null for transfer.");

        EnclosureId oldEnclosureId = (oldEnclosure != null) ? oldEnclosure.getId() : null;
        EnclosureId newEnclosureId = newEnclosure.getId();

        if (oldEnclosure != null && !oldEnclosureId.equals(animal.getCurrentEnclosureId())) {
            throw new IllegalStateException("Animal " + animal.getId() + " is not in the specified source enclosure " + oldEnclosureId +
                    ". Current location: " + animal.getCurrentEnclosureId());
        }
        if (oldEnclosure != null && animal.getCurrentEnclosureId() == null) {
            throw new IllegalStateException("Inconsistency: Animal " + animal.getId() +
                    " is not assigned to any enclosure, but source enclosure " + oldEnclosureId + " was provided.");
        }
        if (oldEnclosure == null && animal.getCurrentEnclosureId() != null) {
            throw new IllegalStateException("Inconsistency: Animal " + animal.getId() +
                    " is assigned to enclosure " + animal.getCurrentEnclosureId() + ", but no source enclosure was provided.");
        }
        if (newEnclosureId.equals(oldEnclosureId)) {
            System.out.println("Animal " + animal.getId() + " is already in enclosure " + newEnclosureId + ". Transfer not needed.");
            return;
        }

        if (oldEnclosure != null) {
            try {
                oldEnclosure.removeAnimal(animal);
            } catch (Exception e) {
                System.err.println("Error removing animal " + animal.getId() + " from enclosure " + oldEnclosureId + ": " + e.getMessage());
                throw new RuntimeException("Failed during removal step of transfer for animal "+ animal.getId(), e);
            }

        } else {
            animal.removeFromEnclosure();
        }

        try {
            newEnclosure.addAnimal(animal);
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.err.println("Failed to add animal " + animal.getId() + " to enclosure " + newEnclosureId + ". Reason: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("Unexpected error adding animal " + animal.getId() + " to enclosure " + newEnclosureId + ": " + e.getMessage());
            throw new RuntimeException("Failed during addition step of transfer for animal "+ animal.getId(), e);
        }

        System.out.println("Successfully transferred animal " + animal.getId() +
                " from enclosure " + (oldEnclosureId != null ? oldEnclosureId : "None") +
                " to enclosure " + newEnclosureId);

        if (eventPublisher != null) {
            eventPublisher.publishEvent(new AnimalMovedEvent(this, animal.getId(), oldEnclosureId, newEnclosureId));
            System.out.println("Published AnimalMovedEvent for animal " + animal.getId());
        }
    }
}
