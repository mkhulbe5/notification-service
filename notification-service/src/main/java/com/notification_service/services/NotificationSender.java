package com.notification_service.services;

import com.notification_service.constants.NotificationType;
import com.notification_service.entities.Notification;

public interface NotificationSender {
    NotificationType getType();
    void send(Notification notification);
}
