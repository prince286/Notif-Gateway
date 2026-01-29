package org.example.notifgateway.models;

import lombok.Data;

import java.util.Map;

@Data
public class NotificationEvent {
    private String eventId;
    private String userId;
    private NotificationType notificationType;
    private  String templateId;
    private String message;

}
