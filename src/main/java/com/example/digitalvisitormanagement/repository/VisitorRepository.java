package com.example.digitalvisitormanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.digitalvisitormanagement.model.Visitor;

@Repository
public interface VisitorRepository extends JpaRepository<Visitor, Long> {
}
