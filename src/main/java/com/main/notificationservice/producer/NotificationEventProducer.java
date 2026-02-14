package com.main.notificationservice.producer;

import com.main.notificationservice.config.KafkaProducerConfig;
import com.main.notificationservice.dto.NotificationEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationEventProducer {
    private static final String TOPIC="notification-events";

    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;
    public NotificationEventProducer(KafkaTemplate<String,NotificationEvent> kafkaTemplate){
        this.kafkaTemplate=kafkaTemplate;
    }

    public void publish(NotificationEvent event){
        kafkaTemplate.send(TOPIC,event.getUserId(),event);
    }
}
