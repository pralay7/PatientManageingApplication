package com.pm.patient_service.exception;


import org.hibernate.validator.internal.util.logging.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice//global interceptor that allows you to consolidate error handling and data formatting in one place rather than repeating code in every controller.
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)// handles the validation errors that jpa throwa on encountering a validation exception
    public ResponseEntity<Map<String, String>> handleValidationException(//It will be a collection of key-value pairs (e.g., "email": "Email is required").
            MethodArgumentNotValidException ex) {//This is the specific "Exception" that Spring throws when a request body fails validation (e.g., when a @Valid or @NotBlank constraint in your Model is violated).

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(
                error -> errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
        //ex.getBindingResult(): This method extracts the "results" of the validation process from the exception. It contains all the details about what went wrong.
//
//.getFieldErrors(): A list of all specific fields that failed validation. For example, if both name and email are wrong, this list will have two items.
    }
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String,String> >handleEmailAlreadyExistsException( EmailAlreadyExistsException ex){
        log.warn("Email address already exists {}",ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("Email","Email already registered");
        return ResponseEntity.badRequest().body(errors);
    }
    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String,String> >handlePatientNotFoundException( EmailAlreadyExistsException ex){
        log.warn("cannot find patient {}",ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("UUID","Cannot find user with given user id");
        return ResponseEntity.badRequest().body(errors);
    }
}
