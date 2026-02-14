package com.main.notificationservice.producer;

import com.main.notificationservice.dto.NotificationEvent;
import com.main.notificationservice.model.Notification;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class DLQProducer {
    private static final String TOPIC="notification-dlq";
    private KafkaTemplate<String, NotificationEvent> template;

    public DLQProducer(KafkaTemplate<String,NotificationEvent> template){
        this.template=template;
    }

    public void publish(NotificationEvent event){
        template.send(TOPIC,event.getUserId(),event);
    }
}
