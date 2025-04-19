package edu.hse.sd.domain.model.animal;

import edu.hse.sd.domain.model.enclosure.EnclosureId;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Objects;


@Entity
@Table(name = "animals")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(exclude = {"currentEnclosureId"})
public class Animal {
    @AttributeOverride(name = "id", column = @Column(name = "id", nullable = false))
    @EmbeddedId
    private AnimalId id;

    @Column(nullable = false)
    private String species;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    private String favoriteFood;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AnimalStatus status;

    @AttributeOverride(name = "id", column = @Column(name = "enclosure_id"))
    @Embedded
    private EnclosureId currentEnclosureId;

    public Animal(AnimalId id, String species, String name, LocalDate dateOfBirth, Gender gender, String favoriteFood) {
        Objects.requireNonNull(id, "Animal ID cannot be null");
        Objects.requireNonNull(species, "Species cannot be null");
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(dateOfBirth, "Date of birth cannot be null");
        Objects.requireNonNull(gender, "Gender cannot be null");
        if (species.isBlank()) throw new IllegalArgumentException("Species cannot be blank");
        if (name.isBlank()) throw new IllegalArgumentException("Name cannot be blank");

        this.id = id;
        this.species = species;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.favoriteFood = favoriteFood;
        this.status = AnimalStatus.HEALTHY;
        this.currentEnclosureId = null;
    }

    public void feed() {
        System.out.println("Feeding animal: " + this.name + " (ID: " + this.id + ")");
    }

    public void heal() {
        if (this.status == AnimalStatus.SICK) {
            this.status = AnimalStatus.HEALTHY;
            System.out.println("Animal " + this.name + " (ID: " + this.id + ") has been healed.");
        } else {
            System.out.println("Animal " + this.name + " (ID: " + this.id + ") is already healthy.");
        }
    }

    public void assignToEnclosure(EnclosureId enclosureId) {
        Objects.requireNonNull(enclosureId, "Cannot assign to a null enclosure ID");
        this.currentEnclosureId = enclosureId;
    }

    public void removeFromEnclosure() {
        if (this.currentEnclosureId != null) {
            this.currentEnclosureId = null;
        }
    }

    public boolean isHealthy() {
        return this.status == AnimalStatus.HEALTHY;
    }

    public boolean isInEnclosure() {
        return this.currentEnclosureId != null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        if (this.id == null || animal.id == null) return false;
        return Objects.equals(id, animal.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
