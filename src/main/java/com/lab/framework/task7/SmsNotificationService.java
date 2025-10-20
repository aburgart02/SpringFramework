package com.lab.framework.task7;

import org.springframework.stereotype.Component;

@Component("smsNotification")
public class SmsNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}