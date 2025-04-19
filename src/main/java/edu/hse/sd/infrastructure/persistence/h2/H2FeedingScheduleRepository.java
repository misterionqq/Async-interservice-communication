package edu.hse.sd.infrastructure.persistence.h2;

import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.feeding.FeedingSchedule;
import edu.hse.sd.domain.model.feeding.FeedingScheduleId;
import edu.hse.sd.domain.model.feeding.ScheduleStatus;
import edu.hse.sd.domain.repository.FeedingScheduleRepository;
import edu.hse.sd.infrastructure.persistence.jpa.SpringDataFeedingScheduleRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@Primary
public class H2FeedingScheduleRepository implements FeedingScheduleRepository {

    private final SpringDataFeedingScheduleRepository jpaRepository;

    public H2FeedingScheduleRepository(SpringDataFeedingScheduleRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FeedingSchedule> findById(FeedingScheduleId id) {
        return jpaRepository.findById(id);
    }

    @Override
    @Transactional
    public void save(FeedingSchedule schedule) {
        jpaRepository.save(schedule);
    }

    @Override
    @Transactional
    public void deleteById(FeedingScheduleId id) {
        jpaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedingSchedule> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return jpaRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedingSchedule> findByAnimalId(AnimalId animalId) {
        return jpaRepository.findByAnimalId(animalId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedingSchedule> findByStatus(ScheduleStatus status) {
        return jpaRepository.findByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedingSchedule> findByAnimalIdAndStatus(AnimalId animalId, ScheduleStatus status) {
        return jpaRepository.findByAnimalIdAndStatus(animalId, status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeedingSchedule> findPendingSchedulesDueBefore(LocalDateTime dateTime) {
        return jpaRepository.findByStatusAndFeedingTimeBefore(ScheduleStatus.PENDING, dateTime);
    }
}