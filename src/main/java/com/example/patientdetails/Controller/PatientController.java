package com.example.patientdetails.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.patientdetails.Services.PatientServices;

@RestController
public class PatientController {

    private final PatientServices service;

     PatientController(PatientServices service) {
        this.service = service;
    }

    @GetMapping("/patients")
    public String home() {
        return service.getMessage();
    }
}