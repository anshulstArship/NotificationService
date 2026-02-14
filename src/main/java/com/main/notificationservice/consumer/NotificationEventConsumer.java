package com.main.notificationservice.consumer;

import com.main.notificationservice.dto.NotificationEvent;
import com.main.notificationservice.helper.NotificationStatus;
import com.main.notificationservice.model.Notification;
import com.main.notificationservice.producer.DLQProducer;
import com.main.notificationservice.producer.NotificationRetryProducer;
import com.main.notificationservice.repository.NotificationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationEventConsumer {

    private NotificationRepository repository;
    private NotificationRetryProducer retryProducer;
    private DLQProducer dlqProducer;
    private static final int MAX_RETRIES=3;

    public NotificationEventConsumer(NotificationRepository repository, NotificationRetryProducer retryProducer, DLQProducer dlqProducer){
        this.repository=repository;
        this.retryProducer=retryProducer;
        this.dlqProducer = dlqProducer;
    }

    @KafkaListener(
            topics="notification-events",
            groupId = "notification-consumer-group-v1"
    )
    public void consume(NotificationEvent event){
        System.out.println("!!!!!!!!!!!!!!!!!!!!!Received Notification Object");

        Notification notification=repository.findById(event.getNotificationId()).orElseThrow();
        // Idempotency Check
        if(notification.getStatus()== NotificationStatus.SENT){ return;}
        try{
            notification.setStatus(NotificationStatus.PROCESSING);
            repository.save(notification);
            throw new RuntimeException("Temporary Failed");
        }catch (Exception e){
            int retries= notification.getRetryCount()+1;
            notification.setRetryCount(retries);
            notification.setStatus(NotificationStatus.RETRYING);
            notification.setFailureReason(e.getMessage());
            repository.save(notification);
            if(retries<=MAX_RETRIES){
                retryProducer.publish(event);
            }else{
                notification.setStatus(NotificationStatus.FAILED);
                repository.save(notification);
                dlqProducer.publish(event);
            }
        }
    }
}
