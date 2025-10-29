package com.example.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("EMAIL")
@Primary
public class EmailNotificationService implements NotificationService{
    @Override
    public void send(String message) {
        System.out.println("-----EMAIL-----");
        System.out.println("Message: " + message);
    }
}
