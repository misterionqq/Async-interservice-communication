package edu.hse.sd.fileanalysisservice.client;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class FileStoringServiceClient {

    private final WebClient webClient;

    public FileStoringServiceClient(@Value("${app.client.file-storing-service.base-url}") String baseUrl) {
        HttpClient httpClient = HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
                .responseTimeout(Duration.ofSeconds(10))
                .doOnConnected(conn ->
                        conn.addHandlerLast(new ReadTimeoutHandler(10, TimeUnit.SECONDS))
                                .addHandlerLast(new WriteTimeoutHandler(10, TimeUnit.SECONDS)));

        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public Mono<String> downloadFileContent(UUID fileId) {
        log.info("Requesting file content for ID: {}", fileId);
        return webClient.get()
                .uri("/{fileId}", fileId)
                .accept(MediaType.TEXT_PLAIN)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, clientResponse -> {
                    log.error("Client error when fetching file {}: {}", fileId, clientResponse.statusCode());
                    return clientResponse.bodyToMono(String.class)
                            .flatMap(errorBody -> Mono.error(new RuntimeException("File not found or client error from FileStoringService: " + errorBody)));
                })
                .onStatus(HttpStatusCode::is5xxServerError, clientResponse -> {
                    log.error("Server error when fetching file {}: {}", fileId, clientResponse.statusCode());
                    return clientResponse.bodyToMono(String.class)
                            .flatMap(errorBody -> Mono.error(new RuntimeException("Server error from FileStoringService: " + errorBody)));
                })
                .bodyToMono(Resource.class)
                .flatMap(resource -> {
                    try {
                        // Мб стоит переделать в потоковый ввод
                        return Mono.just(new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8));
                    } catch (Exception e) {
                        log.error("Error reading resource stream for fileId {}: {}", fileId, e.getMessage());
                        return Mono.error(new RuntimeException("Error reading file content from resource", e));
                    }
                })
                .doOnError(error -> log.error("Error downloading file content for ID {}: {}", fileId, error.getMessage()));
    }
}