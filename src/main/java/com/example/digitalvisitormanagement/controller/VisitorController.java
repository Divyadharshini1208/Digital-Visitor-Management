package com.example.digitalvisitormanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.digitalvisitormanagement.dto.ApiResponse;
import com.example.digitalvisitormanagement.dto.VisitorDTO;
import com.example.digitalvisitormanagement.service.VisitorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Visitors", description = "Visitor management endpoints")
@RestController
@RequestMapping("/api/visitors")
@SecurityRequirement(name = "bearerAuth")
public class VisitorController {

    private final VisitorService visitorService;

    public VisitorController(VisitorService visitorService) {
        this.visitorService = visitorService;
    }

    @Operation(summary = "Create new visitor")
    @PostMapping
    public ResponseEntity<ApiResponse> createVisitor(@Valid @RequestBody VisitorDTO visitorDTO) {
        VisitorDTO created = visitorService.createVisitor(visitorDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(true, "Visitor created successfully", created));
    }

    @Operation(summary = "Get all visitors")
    @GetMapping
    public ResponseEntity<ApiResponse> getAllVisitors() {
        List<VisitorDTO> visitors = visitorService.getAllVisitors();
        return ResponseEntity.ok(new ApiResponse(true, "Visitors retrieved", visitors));
    }

    @Operation(summary = "Get visitor by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getVisitor(
            @Parameter(description = "Visitor ID") @PathVariable Long id) {
        VisitorDTO visitor = visitorService.getVisitor(id);
        return ResponseEntity.ok(new ApiResponse(true, "Visitor found", visitor));
    }
}
