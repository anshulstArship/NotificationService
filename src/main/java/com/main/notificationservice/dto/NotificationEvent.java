package com.main.notificationservice.dto;

import com.main.notificationservice.helper.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class NotificationEvent {
    private Long notificationId;
    private String userId;
    private String payload;
    private NotificationType type;

}
