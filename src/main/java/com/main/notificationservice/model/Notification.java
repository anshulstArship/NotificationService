package com.main.notificationservice.model;

import com.main.notificationservice.helper.NotificationStatus;
import com.main.notificationservice.helper.NotificationType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String payload;
    private String userId;
    private NotificationType type;
    private NotificationStatus status;
    private Instant createdAt;
    private int retryCount;
    private String failureReason;
}
