package com.example.hospitalManagementSpringBoot.repository;

import com.example.hospitalManagementSpringBoot.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment ,Integer> {

}
