package com.KafkaExample.Springboot_kafka.controller;

import com.KafkaExample.Springboot_kafka.kafka.JsonKafka_producer;
import com.KafkaExample.Springboot_kafka.kafka.Kafka_producer;
import com.KafkaExample.Springboot_kafka.payload.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/kafka")
public class JsonMessageController {
    @Autowired
    private JsonKafka_producer jsonKafkaProducer;

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestBody User user) {
        jsonKafkaProducer.sendMessage(user);
        return ResponseEntity.ok("Json message is passed");
    }
}
