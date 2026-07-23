package com.LoanManagementSystem.DTO.notification;

import java.time.LocalDateTime;

import com.LoanManagementSystem.Enums.NotificationChannel;
import com.LoanManagementSystem.Enums.NotificationPriority;
import com.LoanManagementSystem.Enums.NotificationStatus;
import com.LoanManagementSystem.Enums.NotificationType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponseDTO {

    private Long id;

    private String notificationNumber;

    private NotificationType notificationType;

    private NotificationChannel notificationChannel;

    private String subject;

    private String message;

    private NotificationStatus status;

    private LocalDateTime sentAt;

    private LocalDateTime readAt;

    private String recipient;

    private String failureReason;

    private NotificationPriority priority;

    private LocalDateTime scheduledAt;

    private Integer retryCount;

    private Boolean archived;

    private Long customerId;

    private String customerName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}