package com.pm.patient_service.repository;

import com.pm.patient_service.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
// table and id data type
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    //we can write our custom functions that we want to expose to the service layer here
    //as it is an interface only function definition will be here
    boolean existsByEmail(String email);

    Patient findByEmail(String email);
}
