package edu.hse.sd.fileanalysisservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class TextAnalysisResultDto {
    private UUID id;
    private UUID fileId;
    private long paragraphCount;
    private long wordCount;
    private long characterCount;
    private LocalDateTime analyzedAt;
}