package edu.hse.sd.fileanalysisservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class AnalysisRequestDto {
    @NotNull(message = "File ID cannot be null")
    private UUID fileId;
}