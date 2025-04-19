package edu.hse.sd.domain.repository;

import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.feeding.FeedingSchedule;
import edu.hse.sd.domain.model.feeding.FeedingScheduleId;
import edu.hse.sd.domain.model.feeding.ScheduleStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


public interface FeedingScheduleRepository {
    Optional<FeedingSchedule> findById(FeedingScheduleId id);

    void save(FeedingSchedule schedule);
    void deleteById(FeedingScheduleId id);

    List<FeedingSchedule> findAll();
    long count();

    List<FeedingSchedule> findByAnimalId(AnimalId animalId);
    List<FeedingSchedule> findByStatus(ScheduleStatus status);
    List<FeedingSchedule> findByAnimalIdAndStatus(AnimalId animalId, ScheduleStatus status);
    List<FeedingSchedule> findPendingSchedulesDueBefore(LocalDateTime dateTime);
}