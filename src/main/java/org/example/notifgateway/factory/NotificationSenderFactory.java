package org.example.notifgateway.factory;


import org.example.notifgateway.models.NotificationType;
import org.example.notifgateway.service.NotificationSenderService;
import org.example.notifgateway.service.impl.EmailSenderService;
import org.example.notifgateway.service.impl.SMSSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class NotificationSenderFactory {
    Map<NotificationType,NotificationSenderService> senderMap;

    @Autowired
    public NotificationSenderFactory(List<NotificationSenderService> senders){
        this.senderMap = senders.stream()
                .collect(Collectors.toMap(
                        NotificationSenderService::getType,
                        sender -> sender
                ));
    }

    public NotificationSenderService getNotificationService(NotificationType event){
        return senderMap.get(event);
    }
}
