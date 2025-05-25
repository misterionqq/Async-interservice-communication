package edu.hse.sd.fileanalysisservice.controller;

import edu.hse.sd.fileanalysisservice.dto.AnalysisRequestDto;
import edu.hse.sd.fileanalysisservice.dto.TextAnalysisResultDto;
import edu.hse.sd.fileanalysisservice.service.AnalysisService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/analysis")
@RequiredArgsConstructor
@Tag(name = "File Analysis API", description = "API for performing and retrieving text file analysis")
public class AnalysisController {

    private final AnalysisService analysisService;

    @PostMapping
    @Operation(summary = "Analyze a file by its ID",
            description = "Retrieves the file from FileStoringService, performs text analysis (paragraphs, words, chars), and stores the result.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Analysis performed or retrieved successfully",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TextAnalysisResultDto.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid request (e.g., missing fileId)"),
                    @ApiResponse(responseCode = "404", description = "File not found in FileStoringService or analysis result not found for GET"),
                    @ApiResponse(responseCode = "500", description = "Internal server error during analysis or communication")
            })
    public ResponseEntity<TextAnalysisResultDto> triggerAnalysis(
            @Valid @RequestBody AnalysisRequestDto requestDto) {
        try {
            TextAnalysisResultDto result = analysisService.analyzeFile(requestDto.getFileId());
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to analyze file: " + e.getMessage(), e);
        }
    }

    @GetMapping("/{fileId}")
    @Operation(summary = "Get analysis result by file ID",
            description = "Retrieves previously stored analysis results for the given file ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Analysis result found",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TextAnalysisResultDto.class))),
                    @ApiResponse(responseCode = "404", description = "Analysis result not found for the given file ID")
            })
    public ResponseEntity<TextAnalysisResultDto> getAnalysisResult(
            @Parameter(description = "ID of the file for which to retrieve analysis", required = true)
            @PathVariable UUID fileId) {
        return analysisService.getAnalysisResultByFileId(fileId)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Analysis result not found for file ID: " + fileId));
    }
}