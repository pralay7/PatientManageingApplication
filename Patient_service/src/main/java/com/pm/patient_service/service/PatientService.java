package com.pm.patient_service.service;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.exception.EmailAlreadyExistsException;
import com.pm.patient_service.exception.PatientNotFoundException;
import com.pm.patient_service.grpc.BillingServiceGrpcClient;
import com.pm.patient_service.kafka.KafkaProducer;
import com.pm.patient_service.mapper.PatientMapper;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.repository.PatientRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    private PatientRepository patientRepository;
    //dependency injection
    private BillingServiceGrpcClient billingServiceGrpcClient;

    private KafkaProducer kafkaProducer;
    public PatientService(PatientRepository patientRepository
                          //BillingServiceGrpcClient billingServiceGrpcClient,
                          ,KafkaProducer kafkaProducer
    ) {
        this.billingServiceGrpcClient = billingServiceGrpcClient;
        this.patientRepository=patientRepository;
        this.kafkaProducer = kafkaProducer;
    }


    public List<PatientResponseDTO> getPatients(){
        //this converts the response we get from our database to a patient service dto and to do this
        // we need a helper class that will accept a  " domain entity module" and return a dto
        List<Patient> patients= patientRepository.findAll();

        List<PatientResponseDTO> patientResponseDTOS= patients.stream().map(PatientMapper::toDTO).toList();
        return patientResponseDTOS;
    }
    public PatientResponseDTO savePatient(PatientRequestDTO patientRequestDTO){

        if (patientRepository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("this  email is already in use by another user");
        }


        Patient newPatient = patientRepository.save(PatientMapper.toModel(patientRequestDTO));

        //billingServiceGrpcClient.CreateBillingAccount(newPatient.getId().toString(),newPatient.getEmail(),newPatient.getName());

        kafkaProducer.sendPatientEvent(newPatient);

        return PatientMapper.toDTO(newPatient);
    }

    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO){
        Patient existingPatientWithEmail = patientRepository.findByEmail(patientRequestDTO.getEmail());
        Patient patient =patientRepository.findById(id).orElseThrow(()-> new PatientNotFoundException("patient not found with id: "+id));
        if (existingPatientWithEmail != null && !existingPatientWithEmail.getId().equals(id)) {
            throw new EmailAlreadyExistsException("this  email is already in use by another user");
        }
        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setDate_of_birth(LocalDate.parse( patientRequestDTO.getDateOfBirth()));
        patient.setAddress(patientRequestDTO.getAddress());

        Patient upadatedPatient = patientRepository.save(patient);

        return PatientMapper.toDTO(upadatedPatient) ;
    }
    public void deletePatient(UUID id){
        patientRepository.deleteById(id) ;
    }


}
