package com.main.notificationservice.dto;

import com.main.notificationservice.helper.NotificationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@AllArgsConstructor
public class NotificationResponse {
    private Long notificationId;
    private String status;



}
