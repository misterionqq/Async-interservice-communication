package edu.hse.sd.filestoringservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class FileUploadResponseDto {
    private UUID fileId;
    private String message;
    private boolean newUpload;
}