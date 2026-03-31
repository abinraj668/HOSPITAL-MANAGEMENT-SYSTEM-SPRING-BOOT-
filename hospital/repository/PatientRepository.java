package com.Hospital.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Hospital.hospital.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
}