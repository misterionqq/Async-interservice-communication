package edu.hse.sd.filestoringservice.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app.file")
@Getter
@Setter
public class FileStorageProperties {
    private String storagePath = "./storage_data/uploads";
}