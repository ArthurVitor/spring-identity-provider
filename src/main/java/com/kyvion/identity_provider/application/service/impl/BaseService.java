package com.kyvion.identity_provider.application.service.impl;

import com.kyvion.identity_provider.application.context.NotificationContext;

import java.util.List;

public class BaseService {
    private final NotificationContext notificationContext;

    public BaseService(NotificationContext notificationContext) {
        this.notificationContext = notificationContext;
    }

    public void notify(String message) {
        this.notificationContext.addNotification(message);
    }

    public void notify(List<String> messages) {
        this.notificationContext.addNotification(messages);
    }
}
