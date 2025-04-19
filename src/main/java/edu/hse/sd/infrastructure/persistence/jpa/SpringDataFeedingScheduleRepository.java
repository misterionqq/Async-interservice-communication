package edu.hse.sd.infrastructure.persistence.jpa;

import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.feeding.FeedingSchedule;
import edu.hse.sd.domain.model.feeding.FeedingScheduleId;
import edu.hse.sd.domain.model.feeding.ScheduleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SpringDataFeedingScheduleRepository extends JpaRepository<FeedingSchedule, FeedingScheduleId> {

    List<FeedingSchedule> findByAnimalId(AnimalId animalId);

    List<FeedingSchedule> findByStatus(ScheduleStatus status);

    List<FeedingSchedule> findByAnimalIdAndStatus(AnimalId animalId, ScheduleStatus status);

    List<FeedingSchedule> findByStatusAndFeedingTimeBefore(ScheduleStatus status, LocalDateTime dateTime);
}