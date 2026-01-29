package org.example.notifgateway.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.notifgateway.factory.NotificationSenderFactory;
import org.example.notifgateway.models.NotificationEvent;
import org.example.notifgateway.service.NotificationSenderService;
import org.example.notifgateway.service.impl.SMSSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController

public class NotificationController {

    @Autowired
    NotificationSenderFactory notificationSenderFactory;


//    @Autowired
//    SMSSenderService senderService;

    @GetMapping("/test")
    public String hello(){
        return "helloWorld";
    }

    @PostMapping("/send")
    public String send(@RequestBody NotificationEvent event){

        NotificationSenderService senderService = notificationSenderFactory.getNotificationService(event.getNotificationType());
        log.info("trying: "+event.getNotificationType()+" "+event.getMessage()+" ");
        if(senderService == null){
            log.error("Invalid notification type");
            return "Invalid notification type";
        }
        boolean isSent = senderService.send(event);
        if(isSent){
            return "SucessFully send for event :"+event.getNotificationType();
        }
        return "UnSucessful while sending";
    }

}
