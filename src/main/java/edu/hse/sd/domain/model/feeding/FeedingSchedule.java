package edu.hse.sd.domain.model.feeding;

import edu.hse.sd.domain.model.animal.AnimalId;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Objects;


@Entity
@Table(name = "feeding_schedules")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString
public class FeedingSchedule {
    @AttributeOverride(name = "id", column = @Column(name = "id", nullable = false))
    @EmbeddedId
    private FeedingScheduleId id;

    @AttributeOverride(name = "id", column = @Column(name = "animal_id", nullable = false))
    @Embedded
    private AnimalId animalId;

    @Column(nullable = false)
    private LocalDateTime feedingTime;

    @Column(nullable = false)
    private String foodType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScheduleStatus status;

    public FeedingSchedule(FeedingScheduleId id, AnimalId animalId, LocalDateTime feedingTime, String foodType) {
        Objects.requireNonNull(id, "Feeding Schedule ID cannot be null");
        Objects.requireNonNull(animalId, "Animal ID cannot be null for feeding schedule");
        Objects.requireNonNull(feedingTime, "Feeding time cannot be null");
        Objects.requireNonNull(foodType, "Food type cannot be null");
        if (foodType.isBlank()) throw new IllegalArgumentException("Food type cannot be blank");

        this.id = id;
        this.animalId = animalId;
        this.feedingTime = feedingTime;
        this.foodType = foodType;
        this.status = ScheduleStatus.PENDING;
    }

    public void updateSchedule(LocalDateTime newTime, String newFoodType) {
        if (this.status == ScheduleStatus.COMPLETED) {
            throw new IllegalStateException("Cannot update schedule " + this.id + " because it is already completed.");
        }
        Objects.requireNonNull(newTime, "New feeding time cannot be null");
        Objects.requireNonNull(newFoodType, "New food type cannot be null");
        if (newFoodType.isBlank()) throw new IllegalArgumentException("New food type cannot be blank");


        this.feedingTime = newTime;
        this.foodType = newFoodType;
        System.out.println("Feeding schedule " + this.id + " updated.");
    }

    public void markAsDone() {
        if (this.status == ScheduleStatus.PENDING) {
            this.status = ScheduleStatus.COMPLETED;
            System.out.println("Feeding schedule " + this.id + " marked as completed.");
        } else {
            System.out.println("Feeding schedule " + this.id + " was already completed.");
        }
    }

    public boolean isPending() {
        return this.status == ScheduleStatus.PENDING;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FeedingSchedule that = (FeedingSchedule) o;
        if (this.id == null || that.id == null) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}