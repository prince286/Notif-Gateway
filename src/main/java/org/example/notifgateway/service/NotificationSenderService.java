package org.example.notifgateway.service;

import org.example.notifgateway.models.NotificationEvent;
import org.example.notifgateway.models.NotificationType;

public interface NotificationSenderService {
    NotificationType getType();
    public boolean send(NotificationEvent notificationEvent);
}
