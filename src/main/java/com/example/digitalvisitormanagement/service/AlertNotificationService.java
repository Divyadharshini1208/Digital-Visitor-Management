package com.example.digitalvisitormanagement.service;

import java.util.List;

import com.example.digitalvisitormanagement.dto.AlertNotificationDTO;

public interface AlertNotificationService {
    AlertNotificationDTO sendAlert(Long visitLogId);
    AlertNotificationDTO getAlert(Long id);
    List<AlertNotificationDTO> getAllAlerts();
}
