package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}