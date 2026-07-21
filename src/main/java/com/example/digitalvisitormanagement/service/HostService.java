package com.example.digitalvisitormanagement.service;

import java.util.List;

import com.example.digitalvisitormanagement.dto.HostDTO;

public interface HostService {
    HostDTO createHost(HostDTO hostDTO);
    HostDTO getHost(Long id);
    List<HostDTO> getAllHosts();
    HostDTO getHostByEmail(String email);
}
