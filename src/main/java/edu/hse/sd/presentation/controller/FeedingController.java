package edu.hse.sd.presentation.controller;

import edu.hse.sd.application.dto.feeding.*;
import edu.hse.sd.application.service.FeedingApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/feeding-schedules")
@Tag(name = "Feeding Schedules", description = "API for managing animal feeding schedules")
public class FeedingController {

    private final FeedingApplicationService feedingService;

    public FeedingController(FeedingApplicationService feedingService) {
        this.feedingService = feedingService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Add a new feeding schedule", description = "Creates a new feeding schedule for an animal.")
    @ApiResponse(responseCode = "201", description = "Schedule created", content = @Content(schema = @Schema(implementation = FeedingScheduleResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    @ApiResponse(responseCode = "404", description = "Animal specified in the schedule not found")
    public ResponseEntity<FeedingScheduleResponse> addSchedule(@Valid @RequestBody CreateFeedingScheduleRequest request) {
        FeedingScheduleResponse response = feedingService.addSchedule(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get feeding schedule by ID", description = "Retrieves details of a specific feeding schedule.")
    @ApiResponse(responseCode = "200", description = "Schedule found", content = @Content(schema = @Schema(implementation = FeedingScheduleResponse.class)))
    @ApiResponse(responseCode = "404", description = "Schedule not found")
    public ResponseEntity<FeedingScheduleResponse> getScheduleById(
            @Parameter(description = "UUID of the feeding schedule") @PathVariable UUID id) {
        FeedingScheduleResponse response = feedingService.getScheduleById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all feeding schedules", description = "Retrieves a list of all feeding schedules.")
    @ApiResponse(responseCode = "200", description = "List of schedules retrieved")
    public ResponseEntity<List<FeedingScheduleResponse>> getAllSchedules() {
        List<FeedingScheduleResponse> schedules = feedingService.getAllSchedules();
        return ResponseEntity.ok(schedules);
    }

    @GetMapping(value = "/animal/{animalId}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get schedules for a specific animal", description = "Retrieves all feeding schedules associated with a given animal.")
    @ApiResponse(responseCode = "200", description = "List of schedules retrieved")
    @ApiResponse(responseCode = "404", description = "Animal not found")
    public ResponseEntity<List<FeedingScheduleResponse>> getSchedulesForAnimal(
            @Parameter(description = "UUID of the animal") @PathVariable UUID animalId) {
        List<FeedingScheduleResponse> schedules = feedingService.getSchedulesForAnimal(animalId);
        return ResponseEntity.ok(schedules);
    }


    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Update a feeding schedule", description = "Modifies the time and food type of an existing pending schedule.")
    @ApiResponse(responseCode = "200", description = "Schedule updated successfully", content = @Content(schema = @Schema(implementation = FeedingScheduleResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    @ApiResponse(responseCode = "404", description = "Schedule not found")
    @ApiResponse(responseCode = "409", description = "Conflict - Cannot update a completed schedule")
    public ResponseEntity<FeedingScheduleResponse> updateSchedule(
            @Parameter(description = "UUID of the schedule to update") @PathVariable UUID id,
            @Valid @RequestBody UpdateFeedingScheduleRequest request) {
        try {
            FeedingScheduleResponse response = feedingService.updateSchedule(id, request);
            return ResponseEntity.ok(response);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PatchMapping(value = "/{id}/complete", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Mark schedule as done", description = "Marks a pending feeding schedule as completed.")
    @ApiResponse(responseCode = "200", description = "Schedule marked as completed", content = @Content(schema = @Schema(implementation = FeedingScheduleResponse.class)))
    @ApiResponse(responseCode = "404", description = "Schedule not found")
    public ResponseEntity<FeedingScheduleResponse> markScheduleAsDone(
            @Parameter(description = "UUID of the schedule to complete") @PathVariable UUID id) {
        FeedingScheduleResponse response = feedingService.markScheduleAsDone(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a feeding schedule", description = "Removes a feeding schedule by its ID.")
    @ApiResponse(responseCode = "204", description = "Schedule deleted successfully")
    @ApiResponse(responseCode = "404", description = "Schedule not found")
    public ResponseEntity<Void> deleteSchedule(
            @Parameter(description = "UUID of the schedule to delete") @PathVariable UUID id) {
        feedingService.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }
}
