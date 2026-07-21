package com.example.digitalvisitormanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.digitalvisitormanagement.model.VisitLog;

@Repository
public interface VisitLogRepository extends JpaRepository<VisitLog, Long> {
    
    List<VisitLog> findByCheckOutTimeIsNull();
}
