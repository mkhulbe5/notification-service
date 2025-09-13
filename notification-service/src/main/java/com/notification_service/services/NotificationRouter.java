package com.notification_service.services;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.notification_service.constants.NotificationType;
import com.notification_service.entities.Notification;

@Component
public class NotificationRouter {

	private final Map<NotificationType, NotificationSender> senders;

	public NotificationRouter(List<NotificationSender> senderList) {
		this.senders = senderList.stream().collect(Collectors.toMap(NotificationSender::getType, s -> s));
	}

	public void route(Notification n) {
		NotificationSender sender = senders.get(n.getType());
		if (sender == null)
			throw new IllegalArgumentException("No sender for type " + n.getType());
		sender.send(n);
	}
}
