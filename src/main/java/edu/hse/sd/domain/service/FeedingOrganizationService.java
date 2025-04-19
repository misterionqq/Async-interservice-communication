package edu.hse.sd.domain.service;

import edu.hse.sd.domain.model.animal.Animal;
import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.feeding.FeedingSchedule;
import edu.hse.sd.domain.model.feeding.FeedingScheduleId;
import edu.hse.sd.domain.repository.AnimalRepository;
import edu.hse.sd.domain.repository.FeedingScheduleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class FeedingOrganizationService {

    private final FeedingScheduleRepository feedingScheduleRepository;
    private final AnimalRepository animalRepository;

    public FeedingOrganizationService(FeedingScheduleRepository feedingScheduleRepository, AnimalRepository animalRepository) {
        this.feedingScheduleRepository = feedingScheduleRepository;
        this.animalRepository = animalRepository;
    }

    public FeedingSchedule createDefaultSchedule(AnimalId animalId) {
        Animal animal = animalRepository.findById(animalId)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found: " + animalId));

        LocalDateTime nextFeedingTime = LocalDateTime.now().plusHours(8);
        String foodType = animal.getFavoriteFood() != null && !animal.getFavoriteFood().isBlank()
                ? animal.getFavoriteFood()
                : getDefaultFoodForSpecies(animal.getSpecies());

        FeedingSchedule schedule = new FeedingSchedule(
                FeedingScheduleId.generate(),
                animalId,
                nextFeedingTime,
                foodType
        );

        feedingScheduleRepository.save(schedule);
        System.out.println("Created default feeding schedule " + schedule.getId() + " for animal " + animalId);
        return schedule;
    }

    public List<FeedingSchedule> processDueFeedings() {
        LocalDateTime now = LocalDateTime.now();
        List<FeedingSchedule> dueSchedules = feedingScheduleRepository.findPendingSchedulesDueBefore(now);

        for (FeedingSchedule schedule : dueSchedules) {
            try {
                Animal animal = animalRepository.findById(schedule.getAnimalId())
                        .orElseThrow(() -> new IllegalStateException("Animal " + schedule.getAnimalId() + " not found for due schedule " + schedule.getId()));
                animal.feed();

                schedule.markAsDone();
                feedingScheduleRepository.save(schedule);

                System.out.println("Processed feeding for animal " + schedule.getAnimalId() + " via schedule " + schedule.getId());

            } catch (Exception e) {
                System.err.println("Failed to process feeding schedule " + schedule.getId() + ": " + e.getMessage());
            }
        }
        return dueSchedules;
    }

    private String getDefaultFoodForSpecies(String species) {
        if (species.toLowerCase().contains("lion")) return "Meat";
        if (species.toLowerCase().contains("zebra")) return "Grass";
        if (species.toLowerCase().contains("parrot")) return "Seeds";
        return "Standard Zoo Food";
    }
}
