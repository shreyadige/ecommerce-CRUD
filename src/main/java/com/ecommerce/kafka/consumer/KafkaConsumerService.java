package com.ecommerce.kafka.consumer;

import com.ecommerce.kafka.model.Notification;
import com.ecommerce.kafka.service.EmailService;
import com.ecommerce.kafka.service.SmsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Autowired
    private EmailService emailService;

    @Autowired
    private SmsService smsService;

    @KafkaListener(topics = "user_notifications", groupId = "ecommerce_group")
    public void consumeNotification(Notification notification) {
        // Send email
        emailService.sendEmail(notification.getEmail(), "Notification", notification.getMessage());

        // Send SMS
        smsService.sendSms(notification.getPhoneNumber(), notification.getMessage());
    }
}