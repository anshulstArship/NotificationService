package com.main.notificationservice.controllers;

import com.main.notificationservice.dto.NotificationRequest;
import com.main.notificationservice.dto.NotificationResponse;
import com.main.notificationservice.services.NotificationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private NotificationService service;

    public NotificationController(NotificationService service){
        this.service=service;
    }
    @PostMapping
    public NotificationResponse sendNotification(@RequestBody NotificationRequest request){
        return service.sendNotification(request);
    }


}
