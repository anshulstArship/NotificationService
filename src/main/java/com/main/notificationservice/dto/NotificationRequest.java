package com.main.notificationservice.dto;

import com.main.notificationservice.helper.NotificationType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificationRequest {
    private String senderId;
    private String receiverId;
    private String payload;
    private NotificationType type;
}
