package com.example.digitalvisitormanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.digitalvisitormanagement.model.Host;

@Repository
public interface HostRepository extends JpaRepository<Host, Long> {
    
    Optional<Host> findByEmail(String email);
}
