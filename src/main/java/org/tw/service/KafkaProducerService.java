package org.tw.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class KafkaProducerService {

    @Value("${kafka.topic.name}")
    private String topicName;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private final Random random = new Random();

    public void sendMessage(String message) {
        log.info("Sending message to Kafka topic: '{}'", topicName);
        log.info("Message content: '{}'", message);

        String generatedKey = UUID.randomUUID().toString();

        Integer generatedPartitionId = random.nextInt(1, 5);

        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(topicName, generatedPartitionId, generatedKey, message);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
                log.error("Failed to send message to Kafka: {}", ex.getMessage());
            } else {
                log.info("Message sent successfully to topic '{}' with offset: {}",
                        topicName, result.getRecordMetadata().offset());
                log.info("Message published successfully with key '" + generatedKey + "' to partition '" + generatedPartitionId + "'.");
            }
        });
    }
}