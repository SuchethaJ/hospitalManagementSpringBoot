package com.example.hospitalManagementSpringBoot.controller;

import com.example.hospitalManagementSpringBoot.dto.CommonResponse;
import com.example.hospitalManagementSpringBoot.dto.requestDto.DoctorRequestDto;
import com.example.hospitalManagementSpringBoot.service.DoctorService;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
//@RequestMapping("/doctor")
public class DoctorController {

    //constructor injection to take the request and give to service layer
    private final DoctorService doctorService;

    @PostMapping("/createDoctor")
    //@RequestBody is used to map the request body to the DoctorRequestDto object
    public ResponseEntity<CommonResponse> createDoctor( @RequestBody DoctorRequestDto doctorRequestDto){
        //if no error then display common response - false , doctor created successfully and call the service layer method
        return ResponseEntity.ok(new CommonResponse(false,"Doctor created successfully",doctorService.createDoctor(doctorRequestDto)));
    }

    @PutMapping("/updateDoctorById/{id}")
    public ResponseEntity<CommonResponse> updateDoctorById(@PathVariable Integer id, @RequestBody DoctorRequestDto doctorRequestDto){
        return ResponseEntity.ok(new CommonResponse(false,"Doctor updated successfully",doctorService.updateDoctorById(id,doctorRequestDto)));
    }

    @GetMapping("/getDoctorById/{id}")
    public ResponseEntity<CommonResponse> getDoctorById(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false,"Doctor fetched successfully",doctorService.getDoctorById(id)));
    }

    @GetMapping("/getDoctors")
    public ResponseEntity<CommonResponse> getDoctors(){
        return ResponseEntity.ok(new CommonResponse(false,"Doctors fetched successfully",doctorService.getDoctors()));
    }

    @DeleteMapping("/deleteDoctorById/{id}")
    public ResponseEntity<CommonResponse> deleteDoctorById(@PathVariable Integer id) {
        return ResponseEntity.ok(new CommonResponse(false, "Doctor deleted successfully", doctorService.deleteDoctorById(id)));
    }

}
