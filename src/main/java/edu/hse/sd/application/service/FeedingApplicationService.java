package edu.hse.sd.application.service;

import edu.hse.sd.application.dto.feeding.*;
import edu.hse.sd.application.exception.ResourceNotFoundException;
import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.feeding.FeedingSchedule;
import edu.hse.sd.domain.model.feeding.FeedingScheduleId;
import edu.hse.sd.domain.repository.AnimalRepository;
import edu.hse.sd.domain.repository.FeedingScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class FeedingApplicationService {

    private final FeedingScheduleRepository feedingScheduleRepository;
    private final AnimalRepository animalRepository;

    public FeedingApplicationService(FeedingScheduleRepository feedingScheduleRepository, AnimalRepository animalRepository) {
        this.feedingScheduleRepository = feedingScheduleRepository;
        this.animalRepository = animalRepository;
    }

    @Transactional
    public FeedingScheduleResponse addSchedule(CreateFeedingScheduleRequest request) {
        AnimalId animalId = AnimalId.fromString(request.animalId().toString());
        if (!animalRepository.findById(animalId).isPresent()) {
            throw new ResourceNotFoundException("Animal", "id", request.animalId());
        }

        FeedingSchedule schedule = new FeedingSchedule(
                FeedingScheduleId.generate(),
                animalId,
                request.feedingTime(),
                request.foodType()
        );
        feedingScheduleRepository.save(schedule);
        return mapToFeedingScheduleResponse(schedule);
    }

    @Transactional(readOnly = true)
    public FeedingScheduleResponse getScheduleById(UUID id) {
        FeedingSchedule schedule = findScheduleOrFail(id);
        return mapToFeedingScheduleResponse(schedule);
    }

    @Transactional(readOnly = true)
    public List<FeedingScheduleResponse> getAllSchedules() {
        return feedingScheduleRepository.findAll().stream()
                .map(this::mapToFeedingScheduleResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<FeedingScheduleResponse> getSchedulesForAnimal(UUID animalIdUUID) {
        AnimalId animalId = AnimalId.fromString(animalIdUUID.toString());
        if (!animalRepository.findById(animalId).isPresent()) {
            throw new ResourceNotFoundException("Animal", "id", animalIdUUID);
        }
        return feedingScheduleRepository.findByAnimalId(animalId).stream()
                .map(this::mapToFeedingScheduleResponse)
                .collect(Collectors.toList());
    }


    @Transactional
    public FeedingScheduleResponse updateSchedule(UUID id, UpdateFeedingScheduleRequest request) {
        FeedingSchedule schedule = findScheduleOrFail(id);
        schedule.updateSchedule(request.newFeedingTime(), request.newFoodType());
        return mapToFeedingScheduleResponse(schedule);
    }

    @Transactional
    public FeedingScheduleResponse markScheduleAsDone(UUID id) {
        FeedingSchedule schedule = findScheduleOrFail(id);
        schedule.markAsDone();
        return mapToFeedingScheduleResponse(schedule);
    }

    @Transactional
    public void deleteSchedule(UUID id) {
        FeedingSchedule schedule = findScheduleOrFail(id);
        feedingScheduleRepository.deleteById(schedule.getId());
    }

    private FeedingSchedule findScheduleOrFail(UUID id) {
        FeedingScheduleId scheduleId = FeedingScheduleId.fromString(id.toString());
        return feedingScheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new ResourceNotFoundException("FeedingSchedule", "id", id));
    }

    private FeedingScheduleResponse mapToFeedingScheduleResponse(FeedingSchedule schedule) {
        return new FeedingScheduleResponse(
                schedule.getId().getId(),
                schedule.getAnimalId().getId(),
                schedule.getFeedingTime(),
                schedule.getFoodType(),
                schedule.getStatus()
        );
    }
}

