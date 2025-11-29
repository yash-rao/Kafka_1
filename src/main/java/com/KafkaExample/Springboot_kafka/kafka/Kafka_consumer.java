package com.KafkaExample.Springboot_kafka.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Kafka_consumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(Kafka_consumer.class);

    @KafkaListener(topics="myTopic2", groupId = "myGroup")
    public void consume_message(String message) {
        LOGGER.info(String.format("Message received %s",message));

    }
}
