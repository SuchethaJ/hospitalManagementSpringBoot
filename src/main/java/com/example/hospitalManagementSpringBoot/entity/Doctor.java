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
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String specialization;
    private String phoneNumber;

    @OneToMany(mappedBy = "doctor", cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    java.util.List<Appointment> appointments;


}
