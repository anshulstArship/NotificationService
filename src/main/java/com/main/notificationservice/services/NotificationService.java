package com.main.notificationservice.services;

import com.main.notificationservice.dto.NotificationEvent;
import com.main.notificationservice.dto.NotificationRequest;
import com.main.notificationservice.dto.NotificationResponse;
import com.main.notificationservice.helper.NotificationStatus;
import com.main.notificationservice.helper.NotificationType;
import com.main.notificationservice.model.Notification;
import com.main.notificationservice.producer.NotificationEventProducer;
import com.main.notificationservice.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationEventProducer producer;

    public NotificationService(NotificationRepository repository,NotificationEventProducer notificationEventProducer){
        this.notificationRepository=repository;
        this.producer=notificationEventProducer;
    }
    public NotificationResponse sendNotification(NotificationRequest request){
        Notification notification =new Notification();
        notification.setUserId(request.getReceiverId());
        notification.setType(NotificationType.EMAIL);
        notification.setStatus(NotificationStatus.PENDING);
        notification.setCreatedAt(Instant.now());
        notification.setPayload(request.getPayload());
        //notification.setId(1L);
        notificationRepository.save(notification);

        producer.publish(new NotificationEvent(notification.getId(),notification.getUserId(),notification.getPayload(),notification.getType()));

        return new NotificationResponse(notification.getId(),"ACCEPTED");
    }
}
