package com.example.digitalvisitormanagement.service;

import java.util.List;

import com.example.digitalvisitormanagement.dto.AppointmentDTO;

public interface AppointmentService {
    AppointmentDTO createAppointment(Long visitorId, Long hostId, AppointmentDTO appointmentDTO);
    AppointmentDTO getAppointment(Long id);
    List<AppointmentDTO> getAppointmentsForHost(Long hostId);
    List<AppointmentDTO> getAppointmentsForVisitor(Long visitorId);
}
