package com.notification_service.controllers;

import org.springframework.web.bind.annotation.*;

import com.notification_service.constants.NotificationType;
import com.notification_service.entities.Notification;
import com.notification_service.services.NotificationService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

	private final NotificationService service;

	public NotificationController(NotificationService service) {
		this.service = service;
	}

	@PostMapping("/create")
	public Notification create(@RequestParam String tenantId, @RequestParam String employeeId,
			@RequestParam NotificationType type, @RequestParam String message) {
		Notification n = service.create(tenantId, employeeId, type, message);
		service.sendAsync(n.getId());
		return n;
	}
	
	@GetMapping("/unread")
	public List<Notification> unread(@RequestParam String tenantId, @RequestParam String employeeId) {
		return service.getUnread(tenantId, employeeId);
	}

	@PutMapping("/{id}/read")
	public void markRead(@PathVariable Long id) {
		service.markRead(id);
	}
}
