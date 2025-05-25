package edu.hse.sd.filestoringservice.controller;

import edu.hse.sd.filestoringservice.dto.FileMetadataDto;
import edu.hse.sd.filestoringservice.dto.FileUploadResponseDto;
import edu.hse.sd.filestoringservice.entity.FileMetadata;
import edu.hse.sd.filestoringservice.service.FileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "File Storage API", description = "API for uploading, downloading, and managing file metadata")
public class FileController {

    private final FileService fileService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload a new file",
            description = "Stores the uploaded file and its metadata. Performs de-duplication based on file hash.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "File processed successfully (either new upload or existing found)",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = FileUploadResponseDto.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid file or request"),
                    @ApiResponse(responseCode = "500", description = "Internal server error during file processing")
            })
    public ResponseEntity<FileUploadResponseDto> uploadFile(
            @Parameter(description = "File to upload", required = true, content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE))
            @RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Uploaded file is empty");
        }
        FileUploadResponseDto response = fileService.storeFile(file);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{fileId}")
    @Operation(summary = "Download a file by ID",
            description = "Retrieves the content of the file specified by its ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "File content",
                            content = @Content(mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE)),
                    @ApiResponse(responseCode = "404", description = "File not found"),
                    @ApiResponse(responseCode = "500", description = "Error retrieving file")
            })
    public ResponseEntity<Resource> downloadFile(
            @Parameter(description = "ID of the file to download", required = true)
            @PathVariable UUID fileId,
            HttpServletRequest request) {
        Resource resource = fileService.loadFileAsResource(fileId);
        FileMetadata metadata = fileService.getFileMetadata(fileId);

        String contentType = null;
        try {
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
        } catch (IOException ex) {
            log.info("Could not determine file type for resource: {}", resource.getFilename());
        }

        if (metadata.getContentType() != null && !metadata.getContentType().isBlank()) {
            contentType = metadata.getContentType();
        } else if (contentType == null) {
            contentType = "application/octet-stream";
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + metadata.getOriginalFilename() + "\"")
                .body(resource);
    }


    @GetMapping("/{fileId}/metadata")
    @Operation(summary = "Get file metadata by ID",
            description = "Retrieves metadata for the file specified by its ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "File metadata",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = FileMetadataDto.class))),
                    @ApiResponse(responseCode = "404", description = "File metadata not found")
            })
    public ResponseEntity<FileMetadataDto> getFileMetadata(
            @Parameter(description = "ID of the file to get metadata for", required = true)
            @PathVariable UUID fileId) {
        FileMetadata metadata = fileService.getFileMetadata(fileId);
        return ResponseEntity.ok(fileService.convertToDto(metadata));
    }
}