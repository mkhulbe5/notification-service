package com.notification_service.services;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.notification_service.constants.NotificationStatus;
import com.notification_service.constants.NotificationType;
import com.notification_service.entities.Notification;
import com.notification_service.repo.NotificationRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class NotificationService {

	private final NotificationRepository repo;
	private final NotificationRouter router;

	public NotificationService(NotificationRepository repo, NotificationRouter router) {
		this.repo = repo;
		this.router = router;
	}

	public Notification create(String tenantId, String empId, NotificationType type, String message) {
		Notification n = new Notification();
		n.setTenantId(tenantId);
		n.setRecipientEmployeeId(empId);
		n.setType(type);
		n.setMessage(message);
		n.setStatus(NotificationStatus.PENDING);
		n.setCreatedAt(LocalDateTime.now());
		return repo.save(n);
	}

	@Async
	public void sendAsync(Long notificationId) {
		repo.findById(notificationId).ifPresent(n -> {
			try {
				router.route(n);
				n.setStatus(NotificationStatus.SENT);
			} catch (Exception e) {
				n.setStatus(NotificationStatus.FAILED);
			}
			repo.save(n);
		});
	}

	public List<Notification> getUnread(String tenantId, String empId) {
		return repo.findByTenantIdAndRecipientEmployeeIdAndStatus(tenantId, empId, NotificationStatus.PENDING);
	}

	public void markRead(Long id) {
		repo.findById(id).ifPresent(n -> {
			n.setStatus(NotificationStatus.READ);
			n.setReadAt(LocalDateTime.now());
			repo.save(n);
		});
	}
}
