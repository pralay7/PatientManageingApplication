package com.pm.patient_service.kafka;


import com.pm.patient_service.model.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Service
public class KafkaProducer {
    private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);
    private final KafkaTemplate<String,byte[]> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, byte[]>kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;

    }
    public void sendPatientEvent(Patient patient   ) {
        PatientEvent event = PatientEvent.newBuilder()
                .setPatientId(patient.getId().toString())
                .setName(patient.getName())
                .setEmail(patient.getEmail())
                .setEventType("Patient_created")
                .build();
        try{
            kafkaTemplate.send("patient", event.toByteArray()).get();
            log.info("Successfully sent patient event to Kafka!");
        }catch(Exception e){
            log.error("Failed to send patient event to Kafka", e);        }
    }
}
