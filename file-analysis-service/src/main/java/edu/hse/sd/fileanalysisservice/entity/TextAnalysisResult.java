package edu.hse.sd.fileanalysisservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "", indexes = {
        @Index(name = "idx_analysis_file_id", columnList = "fileId", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
public class TextAnalysisResult {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID fileId;

    private long paragraphCount;
    private long wordCount;
    private long characterCount;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private LocalDateTime analyzedAt;

    public TextAnalysisResult(UUID fileId, long paragraphCount, long wordCount, long characterCount) {
        this.fileId = fileId;
        this.paragraphCount = paragraphCount;
        this.wordCount = wordCount;
        this.characterCount = characterCount;
    }
}