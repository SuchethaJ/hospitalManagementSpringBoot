package com.example.hospitalManagementSpringBoot.dto.responseDto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientResponseDto {
    private Integer id;
    private String name;
    private Integer age;
    private String gender;
    private String phoneNumber;
}
