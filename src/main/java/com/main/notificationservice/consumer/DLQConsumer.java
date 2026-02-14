package com.main.notificationservice.consumer;

import com.main.notificationservice.dto.NotificationEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DLQConsumer {

    @KafkaListener(
            topics = "notification-dlq",
            groupId = "notification-dlq-consumer"
    )
    public void consume(NotificationEvent event){
        System.out.println("Notification moved to DLQ");
    }
}
