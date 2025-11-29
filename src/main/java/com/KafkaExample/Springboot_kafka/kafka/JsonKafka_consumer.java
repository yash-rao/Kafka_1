package com.KafkaExample.Springboot_kafka.kafka;

import com.KafkaExample.Springboot_kafka.payload.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class JsonKafka_consumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonKafka_consumer.class);

    @KafkaListener(topics = "myTopic2_json",groupId = "myGroup")
    public void consume(User user) {
        LOGGER.info(String.format("Json message received %s", user.toString()));
        
    }
}
