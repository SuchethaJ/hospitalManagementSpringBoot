package com.example.hospitalManagementSpringBoot.controller;

import com.example.hospitalManagementSpringBoot.dto.CommonResponse;
import com.example.hospitalManagementSpringBoot.dto.requestDto.AppointmentRequestDto;
import com.example.hospitalManagementSpringBoot.service.AppointmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping("/bookAppointment")
    public ResponseEntity<CommonResponse> bookAppointment(@RequestBody AppointmentRequestDto appointmentRequestDto){
        return ResponseEntity.ok(new CommonResponse(false,"Appointment booked succesfully",appointmentService.bookAppointment(appointmentRequestDto)));
    }


}
