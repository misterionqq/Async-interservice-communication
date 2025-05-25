package edu.hse.sd.filestoringservice.service;

import edu.hse.sd.filestoringservice.config.FileStorageProperties;
import edu.hse.sd.filestoringservice.dto.FileMetadataDto;
import edu.hse.sd.filestoringservice.dto.FileUploadResponseDto;
import edu.hse.sd.filestoringservice.entity.FileMetadata;
import edu.hse.sd.filestoringservice.exception.FileNotFoundException;
import edu.hse.sd.filestoringservice.exception.FileStorageException;
import edu.hse.sd.filestoringservice.repository.FileMetadataRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileService {

    private final FileMetadataRepository fileMetadataRepository;
    private final FileStorageProperties fileStorageProperties;
    private Path fileStorageLocation;

    @PostConstruct
    public void init() {
        this.fileStorageLocation = Paths.get(fileStorageProperties.getStoragePath()).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.fileStorageLocation);
            log.info("Created file storage directory: {}", this.fileStorageLocation);
        } catch (Exception ex) {
            log.error("Could not create the directory where the uploaded files will be stored.", ex);
            throw new FileStorageException("Could not create the directory where the uploaded files will be stored.", ex);
        }
    }

    @Transactional
    public FileUploadResponseDto storeFile(MultipartFile file) {
        String originalFilename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        if (originalFilename.contains("..")) {
            throw new FileStorageException("Sorry! Filename contains invalid path sequence " + originalFilename);
        }

        String fileHash;
        try (InputStream inputStream = file.getInputStream()) {
            fileHash = DigestUtils.sha256Hex(inputStream);
        } catch (IOException ex) {
            log.error("Could not calculate hash for file {}", originalFilename, ex);
            throw new FileStorageException("Could not calculate hash for file " + originalFilename, ex);
        }

        Optional<FileMetadata> existingFile = fileMetadataRepository.findByFileHash(fileHash);
        if (existingFile.isPresent()) {
            log.info("File with hash {} already exists. ID: {}", fileHash, existingFile.get().getId());
            return FileUploadResponseDto.builder()
                    .fileId(existingFile.get().getId())
                    .message("File already exists.")
                    .newUpload(false)
                    .build();
        }

        String fileExtension = "";
        int i = originalFilename.lastIndexOf('.');
        if (i > 0) {
            fileExtension = originalFilename.substring(i);
        }
        String storedFilename = UUID.randomUUID() + fileExtension;

        try {
            Path targetLocation = this.fileStorageLocation.resolve(storedFilename);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
            log.info("Stored file {} as {}", originalFilename, storedFilename);

            FileMetadata metadata = new FileMetadata(
                    originalFilename,
                    storedFilename,
                    targetLocation.toString(),
                    fileHash,
                    file.getSize(),
                    file.getContentType()
            );
            FileMetadata savedMetadata = fileMetadataRepository.save(metadata);
            log.info("Saved metadata for file ID: {}", savedMetadata.getId());

            return FileUploadResponseDto.builder()
                    .fileId(savedMetadata.getId())
                    .message("File uploaded successfully.")
                    .newUpload(true)
                    .build();

        } catch (IOException ex) {
            log.error("Could not store file {}", originalFilename, ex);
            throw new FileStorageException("Could not store file " + originalFilename + ". Please try again!", ex);
        }
    }

    @Transactional(readOnly = true)
    public Resource loadFileAsResource(UUID fileId) {
        FileMetadata metadata = fileMetadataRepository.findById(fileId)
                .orElseThrow(() -> new FileNotFoundException("File not found with id " + fileId));

        try {
            Path filePath = Paths.get(metadata.getFilePath()).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            if (resource.exists() && resource.isReadable()) {
                return resource;
            } else {
                log.error("Could not read file: {}", metadata.getFilePath());
                throw new FileStorageException("Could not read file: " + metadata.getOriginalFilename());
            }
        } catch (MalformedURLException ex) {
            log.error("Malformed URL for file path: {}", metadata.getFilePath(), ex);
            throw new FileNotFoundException("File not found " + metadata.getOriginalFilename());
        }
    }

    @Transactional(readOnly = true)
    public FileMetadata getFileMetadata(UUID fileId) {
        return fileMetadataRepository.findById(fileId)
                .orElseThrow(() -> new FileNotFoundException("File metadata not found with id " + fileId));
    }

    public FileMetadataDto convertToDto(FileMetadata metadata) {
        return FileMetadataDto.builder()
                .id(metadata.getId())
                .originalFilename(metadata.getOriginalFilename())
                .fileSize(metadata.getFileSize())
                .contentType(metadata.getContentType())
                .uploadedAt(metadata.getUploadedAt())
                .fileHash(metadata.getFileHash())
                .build();
    }
}