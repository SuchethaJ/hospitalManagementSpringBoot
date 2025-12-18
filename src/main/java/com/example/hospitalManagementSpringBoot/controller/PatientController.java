package com.example.hospitalManagementSpringBoot.controller;

import com.example.hospitalManagementSpringBoot.dto.CommonResponse;
import com.example.hospitalManagementSpringBoot.dto.requestDto.PatientRequestDto;
import com.example.hospitalManagementSpringBoot.dto.responseDto.PatientResponseDto;
import com.example.hospitalManagementSpringBoot.service.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
public class PatientController {
    //Patient Service because we are calling the service layer methods from controller layer
    private final PatientService patientService;

    @PostMapping("/createPatient")
    public ResponseEntity<CommonResponse> createPatient(@RequestBody PatientRequestDto patientRequestDto){
        return ResponseEntity.ok(new CommonResponse(false,"patient created successfully",patientService.createPatient(patientRequestDto)));
    }

    @GetMapping("/getPatientById/{id}")
    public ResponseEntity<CommonResponse> getPatientById(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false,"patient fetched successfully",patientService.getPatientById(id)));
    }

    @PutMapping("/updatePatientById/{id}")
    public ResponseEntity<CommonResponse> updatePatientById(@PathVariable Integer id,@RequestBody PatientRequestDto patientRequestDto){
        return ResponseEntity.ok(new CommonResponse(false,"patient updated successfully", patientService.updatePatientById(id,patientRequestDto)));
    }

    @DeleteMapping("/deletePatientById/{id}")
    public ResponseEntity<CommonResponse> deletePatientById(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false, "patient deleted successfully",patientService.deletePatientById(id)));
    }
}
