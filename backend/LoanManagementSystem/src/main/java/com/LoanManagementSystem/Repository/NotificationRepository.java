package com.LoanManagementSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LoanManagementSystem.Entity.Notification;
import com.LoanManagementSystem.Enums.NotificationStatus;
import com.LoanManagementSystem.Enums.NotificationType;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByCustomerId(Long customerId);

    List<Notification> findByStatus(NotificationStatus status);

    List<Notification> findByNotificationType(NotificationType notificationType);

}