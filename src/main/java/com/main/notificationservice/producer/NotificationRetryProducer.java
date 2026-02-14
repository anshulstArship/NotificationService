package com.main.notificationservice.producer;

import com.main.notificationservice.dto.NotificationEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationRetryProducer {
   private static final String TOPIC="notification-retry";
    private KafkaTemplate<String, NotificationEvent> template;

    public NotificationRetryProducer(KafkaTemplate<String,NotificationEvent> template){
        this.template=template;
    }
    public void publish(NotificationEvent event){
        System.out.println("Retrying!!!!!!!");
        template.send(TOPIC,event.getUserId(),event);
    }
}
