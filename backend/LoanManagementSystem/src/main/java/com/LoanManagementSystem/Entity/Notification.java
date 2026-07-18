package com.LoanManagementSystem.Entity;

import java.time.LocalDateTime;

import com.LoanManagementSystem.Enums.NotificationChannel;
import com.LoanManagementSystem.Enums.NotificationPriority;
import com.LoanManagementSystem.Enums.NotificationStatus;
import com.LoanManagementSystem.Enums.NotificationType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification extends BaseEntity {

	@Column(name = "notification_number", nullable = false, unique = true, length = 20)
	private String notificationNumber;

	@Enumerated(EnumType.STRING)
	@Column(name = "notification_type", nullable = false)
	private NotificationType notificationType;

	@Enumerated(EnumType.STRING)
	@Column(name = "notification_channel", nullable = false)
	private NotificationChannel notificationChannel;

	@Column(nullable = false, length = 200)
	private String subject;

	@Column(nullable = false, length = 2000)
	private String message;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@Builder.Default
	private NotificationStatus status = NotificationStatus.PENDING;

	@Column(name = "sent_at")
	private LocalDateTime sentAt;

	@Column(name = "read_at")
	private LocalDateTime readAt;

	@Column(name = "recipient", nullable = false, length = 100)
	private String recipient;

	@Column(name = "failure_reason", length = 500)
	private String failureReason;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@Builder.Default
	private NotificationPriority priority = NotificationPriority.MEDIUM;

	@Column(name = "scheduled_at")
	private LocalDateTime scheduledAt;

	@Column(name = "retry_count")
	@Builder.Default
	private Integer retryCount = 0;

	@Column(name = "is_archived")
	@Builder.Default
	private Boolean archived = false;
	// ==========================
	// Customer Relationship
	// ==========================

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

}