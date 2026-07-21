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
import com.example.digitalvisitormanagement.dto.HostDTO;
import com.example.digitalvisitormanagement.service.HostService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Hosts", description = "Host/Employee management")
@RestController
@RequestMapping("/api/hosts")
@SecurityRequirement(name = "bearerAuth")
public class HostController {

    private final HostService hostService;

    public HostController(HostService hostService) {
        this.hostService = hostService;
    }

    @Operation(summary = "Create new host")
    @PostMapping
    public ResponseEntity<ApiResponse> createHost(@Valid @RequestBody HostDTO hostDTO) {
        HostDTO created = hostService.createHost(hostDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(true, "Host created successfully", created));
    }

    @Operation(summary = "Get all hosts")
    @GetMapping
    public ResponseEntity<ApiResponse> getAllHosts() {
        List<HostDTO> hosts = hostService.getAllHosts();
        return ResponseEntity.ok(new ApiResponse(true, "Hosts retrieved", hosts));
    }

    @Operation(summary = "Get host by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getHost(
            @Parameter(description = "Host ID") @PathVariable Long id) {
        HostDTO host = hostService.getHost(id);
        return ResponseEntity.ok(new ApiResponse(true, "Host found", host));
    }
}
