package com.KafkaExample.Springboot_kafka.kafka;

import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;

@Service
public class Kafka_producer {
    private static final Logger LOGGER = LoggerFactory.getLogger(Kafka_producer.class);
    private KafkaTemplate<String,String> kafkaTemplate;

    public Kafka_producer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message) {
        LOGGER.info(String.format("Message sent %s",message));
        kafkaTemplate.send("myTopic2",message);
    }
}
