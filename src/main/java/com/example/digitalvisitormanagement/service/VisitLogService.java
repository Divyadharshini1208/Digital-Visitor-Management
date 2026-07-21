package com.example.digitalvisitormanagement.service;

import java.util.List;

import com.example.digitalvisitormanagement.dto.VisitLogDTO;

public interface VisitLogService {
    VisitLogDTO checkInVisitor(Long visitorId, Long hostId, String purpose);
    VisitLogDTO checkOutVisitor(Long visitLogId);
    List<VisitLogDTO> getActiveVisits();
    VisitLogDTO getVisitLog(Long id);
}
