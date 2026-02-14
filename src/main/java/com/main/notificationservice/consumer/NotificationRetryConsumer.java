package com.main.notificationservice.consumer;

import com.main.notificationservice.dto.NotificationEvent;
import com.main.notificationservice.model.Notification;
import com.main.notificationservice.producer.DLQProducer;
import com.main.notificationservice.producer.NotificationEventProducer;
import com.main.notificationservice.repository.NotificationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationRetryConsumer {
    private NotificationRepository repository;
    private NotificationEventProducer notificationEventProducer;
    private DLQProducer dlqProducer;
    public NotificationRetryConsumer(NotificationRepository repository, NotificationEventProducer notificationEventProducer, DLQProducer producer){
        this.repository=repository;
        this.notificationEventProducer = notificationEventProducer;
        this.dlqProducer=producer;
    }

    @KafkaListener(
            topics = "notification-retry",
            groupId = "consumer-retry-group"
    )
    public void consume(NotificationEvent event) throws InterruptedException {
        System.out.println("In Retrying Consumer");

        Notification notification=repository.findById(event.getNotificationId()).orElseThrow();
        int retryCount= notification.getRetryCount();
        if(retryCount==1){
            Thread.sleep(5_000);
        }
        if(retryCount==2) Thread.sleep(5_000);
        if(retryCount==3) Thread.sleep(5_000);

       notificationEventProducer.publish(event);
        //send to original topic
    }
}
