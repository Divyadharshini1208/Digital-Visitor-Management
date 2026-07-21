package com.example.digitalvisitormanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.digitalvisitormanagement.model.AlertNotification;

@Repository
public interface AlertNotificationRepository extends JpaRepository<AlertNotification, Long> {
    
    Optional<AlertNotification> findByVisitLogId(Long visitLogId);
}
