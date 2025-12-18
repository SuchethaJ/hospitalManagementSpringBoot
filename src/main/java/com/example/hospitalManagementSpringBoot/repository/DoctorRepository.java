package com.example.hospitalManagementSpringBoot.repository;

import com.example.hospitalManagementSpringBoot.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

}
