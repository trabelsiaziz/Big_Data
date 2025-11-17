package com.wikiStream.Consumer;


import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;



@Service
@Slf4j
public class Controller {

    @KafkaListener(topics = "wikistream-topic", groupId = "consumer-group")
    public void consumeMessage(String message){
        log.info("Received message: " + message);
    }
}
