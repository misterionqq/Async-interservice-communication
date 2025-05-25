package edu.hse.sd.filestoringservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "file_metadata", indexes = {
        @Index(name = "idx_file_hash", columnList = "fileHash", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
public class FileMetadata {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String originalFilename;

    @Column(nullable = false, unique = true)
    private String storedFilename;

    @Column(nullable = false)
    private String filePath;

    @Column(nullable = false, length = 64)
    private String fileHash;

    @Column(nullable = false)
    private Long fileSize;

    @Column(nullable = false)
    private String contentType;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private LocalDateTime uploadedAt;

    public FileMetadata(String originalFilename, String storedFilename, String filePath, String fileHash, Long fileSize, String contentType) {
        this.originalFilename = originalFilename;
        this.storedFilename = storedFilename;
        this.filePath = filePath;
        this.fileHash = fileHash;
        this.fileSize = fileSize;
        this.contentType = contentType;
    }
}