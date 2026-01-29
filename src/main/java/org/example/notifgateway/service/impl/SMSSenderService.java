package org.example.notifgateway.service.impl;

import org.example.notifgateway.models.NotificationEvent;
import org.example.notifgateway.models.NotificationType;
import org.example.notifgateway.service.NotificationSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class SMSSenderService  implements NotificationSenderService {

    @Autowired
    KafkaTemplate<String,String>kafkaTemplate;

    @Override
    public NotificationType getType() {
        return NotificationType.SMS;
    }

    @Override
    public boolean send(NotificationEvent notificationEvent) {

            kafkaTemplate.send(notificationEvent.getNotificationType().toString(),notificationEvent.toString());
            return true;



    }
}
