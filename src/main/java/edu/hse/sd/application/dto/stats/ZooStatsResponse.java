package edu.hse.sd.application.dto.stats;

public record ZooStatsResponse(
        long totalAnimals,
        long totalEnclosures,
        long freeEnclosures,
        long occupiedEnclosures,
        long sickAnimals
) {}