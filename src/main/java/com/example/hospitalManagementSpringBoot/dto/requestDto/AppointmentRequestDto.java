package com.example.hospitalManagementSpringBoot.dto.requestDto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AppointmentRequestDto {
    private Integer doctorId;
    private Integer patientId;
    private String appointmentDate;
}
