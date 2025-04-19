package edu.hse.sd.domain.model.enclosure;

import edu.hse.sd.domain.model.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;


@Entity
@Table(name = "enclosures")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString
public class Enclosure {
    @AttributeOverride(name = "id", column = @Column(name = "id", nullable = false))
    @EmbeddedId
    private EnclosureId id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnclosureType type;

    @Column(nullable = false)
    private double sizeSqMeters;

    @Column(nullable = false)
    private int maxCapacity;

    @Column(nullable = false)
    private int currentOccupancy;

    public Enclosure(EnclosureId id, EnclosureType type, double sizeSqMeters, int maxCapacity) {
        Objects.requireNonNull(id, "Enclosure ID cannot be null");
        Objects.requireNonNull(type, "Enclosure type cannot be null");
        if (sizeSqMeters <= 0) {
            throw new IllegalArgumentException("Enclosure size must be positive.");
        }
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Enclosure maximum capacity must be positive.");
        }

        this.id = id;
        this.type = type;
        this.sizeSqMeters = sizeSqMeters;
        this.maxCapacity = maxCapacity;
        this.currentOccupancy = 0;
    }

    public void addAnimal(Animal animal) {
        Objects.requireNonNull(animal, "Cannot add a null animal");

        if (isFull()) {
            throw new IllegalStateException("Enclosure " + this.id + " is full. Cannot add animal " + animal.getId());
        }
        if (animal.isInEnclosure() && !animal.getCurrentEnclosureId().equals(this.id)) {
            throw new IllegalStateException("Animal " + animal.getId() + " is already in enclosure " + animal.getCurrentEnclosureId() + ". Must be moved explicitly.");
        }
        if (animal.isInEnclosure() && animal.getCurrentEnclosureId().equals(this.id)) {
            System.out.println("Animal " + animal.getId() + " is already in this enclosure " + this.id);
            return;
        }
        if (!isCompatible(animal)) {
            throw new IllegalArgumentException("Animal " + animal.getId() + " (" + animal.getSpecies() + ")"
                    + " is not compatible with enclosure type " + this.type);
        }

        animal.assignToEnclosure(this.id);
        this.currentOccupancy++;

        System.out.println("Animal " + animal.getName() + " added to enclosure " + this.id);
    }

    public void removeAnimal(Animal animal) {
        Objects.requireNonNull(animal, "Cannot remove a null animal");

        if (!this.id.equals(animal.getCurrentEnclosureId())) {
            throw new IllegalArgumentException("Animal " + animal.getId() + " is not in this enclosure " + this.id +
                    ". It is currently in: " + animal.getCurrentEnclosureId());
        }

        animal.removeFromEnclosure();
        this.currentOccupancy--;
        if (this.currentOccupancy < 0) {
            System.err.println("Warning: Enclosure occupancy went below zero for " + this.id + ". Correcting.");
            this.currentOccupancy = 0;
        }

        System.out.println("Animal " + animal.getName() + " removed from enclosure " + this.id);
    }

    public void clean() {
        System.out.println("Cleaning enclosure: " + this.id + " (Type: " + this.type + ")");
    }

    public boolean isCompatible(Animal animal) {
        Objects.requireNonNull(animal, "Cannot check compatibility for a null animal");
        String species = animal.getSpecies().toLowerCase();

        // TODO: Эта проверка должна быть значительно более сложной, но в тз она вообще требованиями не описана (только в "истории"), поэтому да
        switch (this.type) {
            case CARNIVORE:
                return species.contains("lion") || species.contains("tiger") || species.contains("wolf");
            case HERBIVORE:
            case MIXED_HERBIVORE:
                return !species.contains("lion") && !species.contains("tiger") && !species.contains("wolf");
            case AVIARY:
                return species.contains("parrot") || species.contains("eagle") || species.contains("owl") || species.contains("bird");
            case AQUARIUM:
                return species.contains("fish") || species.contains("shark") || species.contains("dolphin");
            case OTHER:
                return true;
            default:
                return false;
        }
    }

    public boolean isFull() {
        return this.currentOccupancy >= this.maxCapacity;
    }

    public boolean isEmpty() {
        return this.currentOccupancy == 0;
    }

    public int getAvailableCapacity() {
        return this.maxCapacity - this.currentOccupancy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Enclosure enclosure = (Enclosure) o;
        if (this.id == null || enclosure.id == null) return false;
        return Objects.equals(id, enclosure.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
