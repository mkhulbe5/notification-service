package com.notification_service.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.notification_service.constants.NotificationType;
import com.notification_service.entities.Notification;

@Component
public class EmailSesSender implements NotificationSender {

	private final JavaMailSender mailSender;

	@Autowired
	public EmailSesSender(JavaMailSender mailSender) {
		this.mailSender = mailSender;
	}

	@Override
	public NotificationType getType() {
		return NotificationType.EMAIL;
	}

	@Override
	public void send(Notification notification) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo("employee@example.com"); // You can map employeeId → email from Employee Service
		message.setSubject("Notification");
		message.setText(notification.getMessage());
		mailSender.send(message);
		System.out.println("Email sent to " + message.getTo()[0] + " with message: " + notification.getMessage());
	}
}
