package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.DoctorRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.DoctorService;

@RestController
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/doctor")
    public ResponseEntity<Doctor> submitDoctor(@RequestBody Doctor doctor) {
        
        if (doctor.getDid() == null || doctor.getDid().isBlank()) {
            String generated = doctorService.createDoctor(doctor.getDepartment());
            doctor.setDid(generated);
        }

        Doctor saved = doctorRepository.save(doctor);
        return ResponseEntity.ok(saved);
    }

    // Get doctor by ID.

    @GetMapping("/doctor/{did}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable String did)
    {
        Doctor doctor = doctorService.getDoctorById(did);
        return ResponseEntity.ok(doctor);
    }

}
