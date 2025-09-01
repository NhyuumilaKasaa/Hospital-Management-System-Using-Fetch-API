package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.PatientService;

@RestController
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    // Using fetch api

    @PostMapping("/patient")
    public ResponseEntity<Patient> submitPatient(@RequestBody Patient patient) {
        Patient saved = patientRepository.save(patient);
        return ResponseEntity.ok(saved);
    }

    // Find patients by their pateint ID.

    @GetMapping("/patient/{pid}")
    public ResponseEntity<Patient> getPatientByPid(@PathVariable Long pid)
    {
        Patient patient=patientService.getPatientByPid(pid);
        return ResponseEntity.ok(patient);
    }

}
