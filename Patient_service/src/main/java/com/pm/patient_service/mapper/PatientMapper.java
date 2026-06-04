package com.pm.patient_service.mapper;

import com.pm.patient_service.PatientServiceApplication;
import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.model.Patient;

import java.time.LocalDate;

public class PatientMapper {
    public static  PatientResponseDTO toDTO(Patient patient){

        PatientResponseDTO patientDTO= new PatientResponseDTO();
        patientDTO.setEmail(patient.getEmail());
        patientDTO.setId(patient.getId().toString());
        patientDTO.setDateOfBirth(patient.getDate_of_birth().toString());
        patientDTO.setName(patient.getName());
        patientDTO.setAddress(patient.getAddress());

        return  patientDTO;
    }
    public static Patient toModel(PatientRequestDTO patientRequestDTO){
        Patient patient = new Patient();
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setName(patientRequestDTO.getName());
        patient.setRegistered_date(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
        patient.setDate_of_birth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        return patient;
    }
}
