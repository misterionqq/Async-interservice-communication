package edu.hse.sd.presentation.controller;

import edu.hse.sd.application.dto.stats.ZooStatsResponse;
import edu.hse.sd.application.service.StatisticsApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/stats")
@Tag(name = "Statistics", description = "API for retrieving zoo statistics")
public class StatisticsController {

    private final StatisticsApplicationService statisticsService;

    public StatisticsController(StatisticsApplicationService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get zoo statistics", description = "Retrieves overall statistics for the zoo.")
    @ApiResponse(responseCode = "200", description = "Statistics retrieved successfully", content = @Content(schema = @Schema(implementation = ZooStatsResponse.class)))
    public ResponseEntity<ZooStatsResponse> getStatistics() {
        ZooStatsResponse stats = statisticsService.getZooStatistics();
        return ResponseEntity.ok(stats);
    }
}