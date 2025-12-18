package com.example.hospitalManagementSpringBoot.service;

import com.example.hospitalManagementSpringBoot.dto.requestDto.PatientRequestDto;
import com.example.hospitalManagementSpringBoot.dto.responseDto.PatientResponseDto;

public interface PatientService {

    PatientResponseDto createPatient(PatientRequestDto patientRequestDto);

    PatientResponseDto getPatientById(Integer id);

    PatientResponseDto updatePatientById(Integer id, PatientRequestDto patientRequestDto);

    PatientResponseDto deletePatientById(Integer id);
}
