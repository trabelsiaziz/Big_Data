package com.wikiStream.Producer.wiki;

import com.wikiStream.Producer.Services.ProducerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


@Service
@Slf4j
public class StreamConsumer {
    private final WebClient webClient;
    private final ProducerService producerService;

    public StreamConsumer(WebClient.Builder webClientBuilder, ProducerService producerService) {
        this.webClient = webClientBuilder
                .baseUrl("https://stream.wikimedia.org/v2")
                .build();
        this.producerService = producerService;
    }

    public void startConsuming() {
        webClient.get()
                .uri("/stream/recentchange")
                .retrieve()
                .bodyToFlux(String.class)
                .subscribe(
                        event -> {
                            log.info("Received event: {}", event);
                            producerService.sendMessage(event);
                        },
                        error -> log.error("Error in stream: ", error),
                        () -> log.info("Stream completed")
                );
    }
}
