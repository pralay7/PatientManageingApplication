package com.pm.patient_service.dto;

import com.pm.patient_service.dto.validator.OnCreate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {
    @NotNull(message = "name cannot be empty")
    @Size(max=100, message = "name cannot be mor than 100 charecters")
    private String name;

    @NotBlank(message = "email cant be empty")
    @Email(message = "invalid email")
    private String email;

    @NotBlank(message = "date of birth is required")
    private String dateOfBirth;

    @NotBlank(message = "address cannot be empty")
    private String address;

    @NotBlank( groups = OnCreate.class,message = "registered date cannot be empty")
    private String registeredDate ;

    // now for this dto i need a service that will accept this dto  convert the patient request dto to a entity module

    public String getName() {
        return name;
    }



    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(String registeredDate) {
        this.registeredDate = registeredDate;
    }
}
