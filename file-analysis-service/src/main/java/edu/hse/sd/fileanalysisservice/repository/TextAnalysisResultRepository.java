package edu.hse.sd.fileanalysisservice.repository;

import edu.hse.sd.fileanalysisservice.entity.TextAnalysisResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TextAnalysisResultRepository extends JpaRepository<TextAnalysisResult, UUID> {
    Optional<TextAnalysisResult> findByFileId(UUID fileId);
}