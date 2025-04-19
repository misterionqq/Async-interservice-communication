package edu.hse.sd.presentation.controller;

import edu.hse.sd.application.dto.animal.*;
import edu.hse.sd.application.service.AnimalApplicationService;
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
@RequestMapping("/api/v1/animals")
@Tag(name = "Animals", description = "API for managing zoo animals")
public class AnimalController {

    private final AnimalApplicationService animalService;

    public AnimalController(AnimalApplicationService animalService) {
        this.animalService = animalService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Add a new animal", description = "Creates a new animal record in the zoo.")
    @ApiResponse(responseCode = "201", description = "Animal created successfully", content = @Content(schema = @Schema(implementation = AnimalResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    public ResponseEntity<AnimalResponse> addAnimal(@Valid @RequestBody CreateAnimalRequest request) {
        AnimalResponse response = animalService.addAnimal(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get animal by ID", description = "Retrieves details of a specific animal.")
    @ApiResponse(responseCode = "200", description = "Animal found", content = @Content(schema = @Schema(implementation = AnimalResponse.class)))
    @ApiResponse(responseCode = "404", description = "Animal not found")
    public ResponseEntity<AnimalResponse> getAnimalById(
            @Parameter(description = "UUID of the animal to retrieve") @PathVariable UUID id) {
        AnimalResponse response = animalService.getAnimalById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all animals", description = "Retrieves a list of all animals in the zoo.")
    @ApiResponse(responseCode = "200", description = "List of animals retrieved")
    public ResponseEntity<List<AnimalResponse>> getAllAnimals() {
        List<AnimalResponse> animals = animalService.getAllAnimals();
        return ResponseEntity.ok(animals);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an animal", description = "Removes an animal record by its ID. Fails if the animal is in an enclosure.")
    @ApiResponse(responseCode = "204", description = "Animal deleted successfully")
    @ApiResponse(responseCode = "404", description = "Animal not found")
    @ApiResponse(responseCode = "409", description = "Conflict - Animal is still in an enclosure")
    public ResponseEntity<Void> deleteAnimal(
            @Parameter(description = "UUID of the animal to delete") @PathVariable UUID id) {
        try {
            animalService.deleteAnimal(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PutMapping(value = "/{id}/move", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Move an animal", description = "Moves an animal to a different enclosure.")
    @ApiResponse(responseCode = "200", description = "Animal moved successfully", content = @Content(schema = @Schema(implementation = AnimalResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input data (e.g., target enclosure full/incompatible)")
    @ApiResponse(responseCode = "404", description = "Animal or Target Enclosure not found")
    @ApiResponse(responseCode = "409", description = "Conflict - Business rule violation during move")
    public ResponseEntity<AnimalResponse> moveAnimal(
            @Parameter(description = "UUID of the animal to move") @PathVariable UUID id,
            @Valid @RequestBody MoveAnimalRequest request) {
        try {
            AnimalResponse response = animalService.moveAnimal(id, request);
            return ResponseEntity.ok(response);
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.err.println("Move failed: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @PatchMapping(value = "/{id}/heal", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Heal an animal", description = "Changes the status of a sick animal to healthy.")
    @ApiResponse(responseCode = "200", description = "Animal healed", content = @Content(schema = @Schema(implementation = AnimalResponse.class)))
    @ApiResponse(responseCode = "404", description = "Animal not found")
    public ResponseEntity<AnimalResponse> healAnimal(
            @Parameter(description = "UUID of the animal to heal") @PathVariable UUID id) {
        AnimalResponse response = animalService.healAnimal(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/{id}/feed", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Feed an animal", description = "Triggers the feed action for an animal (conceptual).")
    @ApiResponse(responseCode = "200", description = "Animal feed action triggered", content = @Content(schema = @Schema(implementation = AnimalResponse.class)))
    @ApiResponse(responseCode = "404", description = "Animal not found")
    public ResponseEntity<AnimalResponse> feedAnimal(
            @Parameter(description = "UUID of the animal to feed") @PathVariable UUID id) {
        AnimalResponse response = animalService.feedAnimal(id);
        return ResponseEntity.ok(response);
    }
}