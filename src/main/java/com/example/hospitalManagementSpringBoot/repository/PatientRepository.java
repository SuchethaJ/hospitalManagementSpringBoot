package com.example.hospitalManagementSpringBoot.repository;

import com.example.hospitalManagementSpringBoot.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
}
