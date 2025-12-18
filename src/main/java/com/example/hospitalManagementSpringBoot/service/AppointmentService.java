package com.example.hospitalManagementSpringBoot.service;

import com.example.hospitalManagementSpringBoot.dto.requestDto.AppointmentRequestDto;
import com.example.hospitalManagementSpringBoot.dto.responseDto.AppointmentResponseDto;

public interface AppointmentService {
    AppointmentResponseDto bookAppointment(AppointmentRequestDto appointmentRequestDto);
}
