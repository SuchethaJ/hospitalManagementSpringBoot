package com.example.hospitalManagementSpringBoot.service.serviceImpl;

import com.example.hospitalManagementSpringBoot.dto.requestDto.PatientRequestDto;
import com.example.hospitalManagementSpringBoot.dto.responseDto.PatientResponseDto;
import com.example.hospitalManagementSpringBoot.entity.Patient;
import com.example.hospitalManagementSpringBoot.repository.PatientRepository;
import com.example.hospitalManagementSpringBoot.service.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public PatientResponseDto createPatient(PatientRequestDto patientRequestDto) {
        Patient patient=new Patient();
        BeanUtils.copyProperties( patientRequestDto,patient);
        patientRepository.save(patient);
        PatientResponseDto patientResponseDto=new PatientResponseDto();
        BeanUtils.copyProperties(patient,patientResponseDto);
        return patientResponseDto;
    }

    @Override
    public PatientResponseDto getPatientById(Integer id) {
        Patient patient = patientRepository.findById(id).orElseThrow(()->new RuntimeException("Patient Not Found"));
        PatientResponseDto patientResponseDto=new PatientResponseDto();
        BeanUtils.copyProperties(patient,patientResponseDto);
        return patientResponseDto;
    }

    @Override
    public PatientResponseDto updatePatientById(Integer id, PatientRequestDto patientRequestDto) {
        Patient patient =patientRepository.findById(id).orElseThrow(()->new RuntimeException("Patient not found"));
        BeanUtils.copyProperties(patientRequestDto,patient);
        Patient updatedPatient = patientRepository.save(patient);
        PatientResponseDto patientResponseDto=new PatientResponseDto();
        BeanUtils.copyProperties(updatedPatient,patientResponseDto);
        return patientResponseDto;
    }

    @Override
    public PatientResponseDto deletePatientById(Integer id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient not found"));
        patientRepository.delete(patient);
        PatientResponseDto patientResponseDto = new PatientResponseDto();
        BeanUtils.copyProperties(patient, patientResponseDto);
        return patientResponseDto;
    }

}
