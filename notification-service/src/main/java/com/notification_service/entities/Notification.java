package com.notification_service.entities;

import java.time.LocalDateTime;

import com.notification_service.constants.NotificationStatus;
import com.notification_service.constants.NotificationType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "notifications")
public class Notification {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String tenantId; // ✅ Tenant filter

	@Column(nullable = false)
	private String recipientEmployeeId;

	@Enumerated(EnumType.STRING)
	private NotificationType type;

	private String message;

	@Enumerated(EnumType.STRING)
	private NotificationStatus status;

	private LocalDateTime createdAt;
	private LocalDateTime readAt;

	// getters/setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTenantId() {
		return tenantId;
	}

	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

	public String getRecipientEmployeeId() {
		return recipientEmployeeId;
	}

	public void setRecipientEmployeeId(String recipientEmployeeId) {
		this.recipientEmployeeId = recipientEmployeeId;
	}

	public NotificationType getType() {
		return type;
	}

	public void setType(NotificationType type) {
		this.type = type;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public NotificationStatus getStatus() {
		return status;
	}

	public void setStatus(NotificationStatus status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getReadAt() {
		return readAt;
	}

	public void setReadAt(LocalDateTime readAt) {
		this.readAt = readAt;
	}

}
