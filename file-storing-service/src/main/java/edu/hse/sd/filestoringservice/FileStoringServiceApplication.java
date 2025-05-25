package edu.hse.sd.filestoringservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import edu.hse.sd.filestoringservice.config.FileStorageProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(FileStorageProperties.class)
public class FileStoringServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FileStoringServiceApplication.class, args);
    }

}