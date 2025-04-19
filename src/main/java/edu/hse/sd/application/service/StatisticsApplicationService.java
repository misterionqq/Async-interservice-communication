package edu.hse.sd.application.service;

import edu.hse.sd.application.dto.stats.ZooStatsResponse;
import edu.hse.sd.domain.model.animal.AnimalStatus;
import edu.hse.sd.domain.service.ZooStatisticsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class StatisticsApplicationService {

    private final ZooStatisticsService zooStatisticsService;

    public StatisticsApplicationService(ZooStatisticsService zooStatisticsService) {
        this.zooStatisticsService = zooStatisticsService;
    }

    @Transactional(readOnly = true)
    public ZooStatsResponse getZooStatistics() {
        long totalAnimals = zooStatisticsService.getTotalAnimals();
        long totalEnclosures = zooStatisticsService.getTotalEnclosures();
        long freeEnclosures = zooStatisticsService.getFreeEnclosuresCount();
        long occupiedEnclosures = zooStatisticsService.getOccupiedEnclosuresCount();
        long sickAnimals = zooStatisticsService.countAnimalsByStatus(AnimalStatus.SICK);

        return new ZooStatsResponse(
                totalAnimals,
                totalEnclosures,
                freeEnclosures,
                occupiedEnclosures,
                sickAnimals
        );
    }
}