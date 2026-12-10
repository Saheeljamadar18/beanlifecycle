package com.saheel.MODULE1.INTRODUCTION.Impl;

import com.saheel.MODULE1.INTRODUCTION.NotificationService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "notification.type", havingValue = "email", matchIfMissing = true)
public class EmailNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("Email sending---" + message);
    }
}