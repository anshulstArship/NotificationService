package com.main.notificationservice.config;

import com.main.notificationservice.dto.NotificationEvent;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

@Configuration
public class KafkaProducerConfig {

    public KafkaTemplate<String, NotificationEvent> kafkaTemplate(ProducerFactory<String,NotificationEvent> factory){
        return new KafkaTemplate<>(factory);
    }
}
