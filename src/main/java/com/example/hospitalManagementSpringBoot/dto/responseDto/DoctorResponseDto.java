package com.example.hospitalManagementSpringBoot.dto.responseDto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class DoctorResponseDto {
    private Integer id;
    private String name;
    private String specialization;
    private String phoneNumber;
}
