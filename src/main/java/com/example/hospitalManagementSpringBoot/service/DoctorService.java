package com.example.hospitalManagementSpringBoot.service;

import com.example.hospitalManagementSpringBoot.dto.requestDto.DoctorRequestDto;
import com.example.hospitalManagementSpringBoot.dto.responseDto.DoctorResponseDto;

import java.util.List;

public interface DoctorService {
    //we return instead of void because we want to return the created doctor details
    DoctorResponseDto createDoctor(DoctorRequestDto doctorRequestDto);

    DoctorResponseDto updateDoctorById(Integer id, DoctorRequestDto doctorRequestDto);

    DoctorResponseDto getDoctorById(Integer id);

    List<DoctorResponseDto> getDoctors();

    DoctorResponseDto deleteDoctorById(Integer id);
}
