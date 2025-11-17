package com.wikiStream.Producer.Controllers;

import com.wikiStream.Producer.Services.ProducerService;
import com.wikiStream.Producer.wiki.StreamConsumer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/wiki")
public class ProdController {

    private final ProducerService producer;
    private final StreamConsumer streamConsumer;

    @PostMapping
    public ResponseEntity<String> publishMessage(
            @RequestBody String message
    ){
        producer.sendMessage(message);
        return ResponseEntity.ok("Message published to Kafka topic");
    }

    @GetMapping
    public void StartStream(){
        streamConsumer.startConsuming();
    }

}
