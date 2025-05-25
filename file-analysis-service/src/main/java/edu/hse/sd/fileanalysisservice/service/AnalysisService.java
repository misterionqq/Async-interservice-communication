package edu.hse.sd.fileanalysisservice.service;

import edu.hse.sd.fileanalysisservice.client.FileStoringServiceClient;
import edu.hse.sd.fileanalysisservice.dto.TextAnalysisResultDto;
import edu.hse.sd.fileanalysisservice.entity.TextAnalysisResult;
import edu.hse.sd.fileanalysisservice.repository.TextAnalysisResultRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
@Slf4j
public class AnalysisService {

    private final TextAnalysisResultRepository analysisResultRepository;
    private final FileStoringServiceClient fileStoringServiceClient;

    @Transactional
    public TextAnalysisResultDto analyzeFile(UUID fileId) {
        Optional<TextAnalysisResult> existingResult = analysisResultRepository.findByFileId(fileId);
        if (existingResult.isPresent()) {
            log.info("Analysis result for fileId {} already exists. Returning cached.", fileId);
            return convertToDto(existingResult.get());
        }

        log.info("Fetching file content for analysis, fileId: {}", fileId);
        String fileContent = fileStoringServiceClient.downloadFileContent(fileId)
                .block();

        if (fileContent == null || fileContent.isEmpty()) {
            log.warn("Received empty content for fileId: {}", fileId);
            throw new RuntimeException("File content is empty or could not be retrieved for fileId: " + fileId);
        }

        log.info("Performing analysis for fileId: {}", fileId);
        long charCount = fileContent.length();
        long wordCount = countWords(fileContent);
        long paragraphCount = countParagraphs(fileContent);

        TextAnalysisResult newAnalysis = new TextAnalysisResult(fileId, paragraphCount, wordCount, charCount);
        TextAnalysisResult savedAnalysis = analysisResultRepository.save(newAnalysis);
        log.info("Saved new analysis result for fileId: {}, analysisId: {}", fileId, savedAnalysis.getId());

        return convertToDto(savedAnalysis);
    }

    @Transactional(readOnly = true)
    public Optional<TextAnalysisResultDto> getAnalysisResultByFileId(UUID fileId) {
        return analysisResultRepository.findByFileId(fileId).map(this::convertToDto);
    }


    private long countWords(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] words = text.trim().split("\\s+");
        return words.length;
    }

    private long countParagraphs(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String trimmedText = text.trim();
        if (trimmedText.isEmpty()) {
            return 0;
        }
        return Pattern.compile("(?m)(^\\s*$)+", Pattern.MULTILINE)
                .splitAsStream(trimmedText)
                .filter(paragraph -> !paragraph.trim().isEmpty())
                .count();
    }

    private TextAnalysisResultDto convertToDto(TextAnalysisResult entity) {
        return TextAnalysisResultDto.builder()
                .id(entity.getId())
                .fileId(entity.getFileId())
                .paragraphCount(entity.getParagraphCount())
                .wordCount(entity.getWordCount())
                .characterCount(entity.getCharacterCount())
                .analyzedAt(entity.getAnalyzedAt())
                .build();
    }
}