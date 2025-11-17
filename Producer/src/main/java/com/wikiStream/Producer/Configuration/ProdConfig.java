package com.wikiStream.Producer.Configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
public class ProdConfig {

    @Bean
    public NewTopic kafkaTopic(){
        return TopicBuilder
                .name("wikistream-topic")
                .build();
    }


    @Bean
    public WebClient.Builder webClientBuilder(){
        return WebClient.builder();
    }
}
