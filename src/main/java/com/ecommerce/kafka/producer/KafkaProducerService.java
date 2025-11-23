package com.ecommerce.kafka.producer;

import com.ecommerce.kafka.model.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Notification> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Notification> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void sendNotification(String topic, Notification notification) {
        kafkaTemplate.send(topic, notification);
    }
}