package com.example.hospitalManagementSpringBoot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String appointmentDate;
    private String status;

    @ManyToOne()
    @JoinColumn(name="doctor_id")
    private Doctor doctor;

    @ManyToOne()
    @JoinColumn(name="patient_id")
    private Patient patient;


}
