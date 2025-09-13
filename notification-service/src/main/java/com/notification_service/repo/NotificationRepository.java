package com.notification_service.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notification_service.constants.NotificationStatus;
import com.notification_service.entities.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
	List<Notification> findByTenantIdAndRecipientEmployeeIdAndStatus(String tenantId, String employeeId,
			NotificationStatus status);
}
