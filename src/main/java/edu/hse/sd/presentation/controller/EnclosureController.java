package edu.hse.sd.presentation.controller;

import edu.hse.sd.application.dto.animal.AnimalResponse;
import edu.hse.sd.application.dto.enclosure.CreateEnclosureRequest;
import edu.hse.sd.application.dto.enclosure.EnclosureResponse;
import edu.hse.sd.application.service.EnclosureApplicationService;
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
@RequestMapping("/api/v1/enclosures")
@Tag(name = "Enclosures", description = "API for managing zoo enclosures")
public class EnclosureController {

    private final EnclosureApplicationService enclosureService;

    public EnclosureController(EnclosureApplicationService enclosureService) {
        this.enclosureService = enclosureService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Add a new enclosure", description = "Creates a new enclosure record.")
    @ApiResponse(responseCode = "201", description = "Enclosure created", content = @Content(schema = @Schema(implementation = EnclosureResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    public ResponseEntity<EnclosureResponse> addEnclosure(@Valid @RequestBody CreateEnclosureRequest request) {
        EnclosureResponse response = enclosureService.addEnclosure(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get enclosure by ID", description = "Retrieves details of a specific enclosure.")
    @ApiResponse(responseCode = "200", description = "Enclosure found", content = @Content(schema = @Schema(implementation = EnclosureResponse.class)))
    @ApiResponse(responseCode = "404", description = "Enclosure not found")
    public ResponseEntity<EnclosureResponse> getEnclosureById(
            @Parameter(description = "UUID of the enclosure") @PathVariable UUID id) {
        EnclosureResponse response = enclosureService.getEnclosureById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all enclosures", description = "Retrieves a list of all enclosures.")
    @ApiResponse(responseCode = "200", description = "List of enclosures retrieved")
    public ResponseEntity<List<EnclosureResponse>> getAllEnclosures() {
        List<EnclosureResponse> enclosures = enclosureService.getAllEnclosures();
        return ResponseEntity.ok(enclosures);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an enclosure", description = "Removes an enclosure by ID. Fails if the enclosure is not empty.")
    @ApiResponse(responseCode = "204", description = "Enclosure deleted successfully")
    @ApiResponse(responseCode = "404", description = "Enclosure not found")
    @ApiResponse(responseCode = "409", description = "Conflict - Enclosure is not empty")
    public ResponseEntity<Void> deleteEnclosure(
            @Parameter(description = "UUID of the enclosure to delete") @PathVariable UUID id) {
        try {
            enclosureService.deleteEnclosure(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PostMapping("/{id}/clean")
    @Operation(summary = "Clean an enclosure", description = "Triggers the cleaning action for a specific enclosure.")
    @ApiResponse(responseCode = "204", description = "Cleaning action triggered")
    @ApiResponse(responseCode = "404", description = "Enclosure not found")
    public ResponseEntity<Void> cleanEnclosure(
            @Parameter(description = "UUID of the enclosure to clean") @PathVariable UUID id) {
        enclosureService.cleanEnclosure(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/{id}/animals", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get animals in enclosure", description = "Retrieves a list of animals currently residing in a specific enclosure.")
    @ApiResponse(responseCode = "200", description = "List of animals retrieved")
    @ApiResponse(responseCode = "404", description = "Enclosure not found")
    public ResponseEntity<List<AnimalResponse>> getAnimalsInEnclosure(
            @Parameter(description = "UUID of the enclosure") @PathVariable UUID id) {
        List<AnimalResponse> animals = enclosureService.getAnimalsInEnclosure(id);
        return ResponseEntity.ok(animals);
    }
}
