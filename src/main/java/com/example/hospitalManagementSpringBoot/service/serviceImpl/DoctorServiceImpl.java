package com.example.hospitalManagementSpringBoot.service.serviceImpl;

import com.example.hospitalManagementSpringBoot.dto.requestDto.DoctorRequestDto;
import com.example.hospitalManagementSpringBoot.dto.responseDto.DoctorResponseDto;
import com.example.hospitalManagementSpringBoot.entity.Doctor;
import com.example.hospitalManagementSpringBoot.repository.DoctorRepository;
import com.example.hospitalManagementSpringBoot.service.DoctorService;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRespository;
    @Override
    public DoctorResponseDto createDoctor(DoctorRequestDto doctorRequestDto) {
        //create a doctor entity object
        Doctor doctor=new Doctor();
        //copy properties from doctorRequestDto to doctor entity
        BeanUtils.copyProperties(doctorRequestDto,doctor);
        //save the doctor entity to the database
        Doctor savedDoctor=doctorRespository.save(doctor);
        //prepare the response dto
        DoctorResponseDto doctorResponseDto=new DoctorResponseDto();
        //copy properties from saved doctor entity to response dto
        BeanUtils.copyProperties(savedDoctor,doctorResponseDto);
        //return the response dto
        return doctorResponseDto;

    }

    @Override
    public DoctorResponseDto updateDoctorById(Integer id, DoctorRequestDto doctorRequestDto) {
        Doctor doctor=doctorRespository.findById(id).orElseThrow(()->new RuntimeException("Doctor not found"));
        BeanUtils.copyProperties(doctorRequestDto,doctor);
        Doctor updatedDoctor=doctorRespository.save(doctor);
        DoctorResponseDto doctorResponseDto=new DoctorResponseDto();
        BeanUtils.copyProperties(updatedDoctor,doctorResponseDto);
        return doctorResponseDto;
    }

    @Override
    public DoctorResponseDto getDoctorById(Integer id) {
        Doctor doctor=doctorRespository.findById(id).orElseThrow(()->new RuntimeException("Doctor not found"));
        DoctorResponseDto doctorResponseDto=new DoctorResponseDto();
        BeanUtils.copyProperties(doctor,doctorResponseDto);
        return doctorResponseDto;
    }

    @Override
    public List<DoctorResponseDto> getDoctors() {
        List<Doctor> doctorList=doctorRespository.findAll();
        //convert list of doctor entity to list of doctor response dto
        List<DoctorResponseDto> doctorResponseDtoList = new ArrayList<>();
        for(Doctor doctor:doctorList){
            DoctorResponseDto doctorResponseDto=new DoctorResponseDto();
            BeanUtils.copyProperties(doctor,doctorResponseDto);
            doctorResponseDtoList.add(doctorResponseDto);
        }
        return doctorResponseDtoList;
    }

    @Override
    public DoctorResponseDto deleteDoctorById(Integer id) {
        Doctor doctor=doctorRespository.findById(id).orElseThrow(()->new RuntimeException("Doctor not found"));
        doctorRespository.delete(doctor);
        DoctorResponseDto doctorResponseDto=new DoctorResponseDto();
        BeanUtils.copyProperties(doctor,doctorResponseDto);
        return doctorResponseDto;
    }


}
