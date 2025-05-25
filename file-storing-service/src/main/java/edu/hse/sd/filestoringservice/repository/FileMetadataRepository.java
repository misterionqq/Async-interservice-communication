package edu.hse.sd.filestoringservice.repository;

import edu.hse.sd.filestoringservice.entity.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FileMetadataRepository extends JpaRepository<FileMetadata, UUID> {

    Optional<FileMetadata> findByFileHash(String fileHash);

    Optional<FileMetadata> findById(UUID id);
}