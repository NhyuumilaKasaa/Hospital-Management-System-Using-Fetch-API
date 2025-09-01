package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Doctor;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.MedicalRecord;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.MedicalRecordRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.MedicalRecordService;
import com.HospitalManagementSystem.HospitalManagementSystem.Dto.MedicalRecordDto;

import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.DoctorRepository;

@RestController
public class MedicalRecordController {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private MedicalRecordService medicalRecordService;

    // Using fetch api.
    @PostMapping("/medicalrecord")
    public ResponseEntity<MedicalRecord> submitMedicalRecord(@RequestBody MedicalRecordDto dto) {

        Patient patient = patientRepository.findByPid(dto.getPid());
        Doctor doctor = doctorRepository.findByDid(dto.getDid());

        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setPid(patient);
        medicalRecord.setDid(doctor);
        medicalRecord.setDiagnosis(dto.getDiagnosis());
        medicalRecord.setPrescription(dto.getPrescription());
        medicalRecord.setTestDone(dto.getTestDone());

        MedicalRecord saved = medicalRecordRepository.save(medicalRecord);
        return ResponseEntity.ok(saved);
    }

    // Find medical records by patient ID.

    @GetMapping("/medicalrecord/{pid}")
    public ResponseEntity<List<MedicalRecord>> getMedicalRecordByPid(@PathVariable Long pid) {

        List<MedicalRecord> medicalRecords = medicalRecordService.getMedicalRecordsByPatientId(pid);
        return ResponseEntity.ok(medicalRecords);
    }

    // Update medical record by patient ID.

    @PatchMapping("/medicalrecord/{pid}")
    public ResponseEntity<MedicalRecord> updateRecord(
        @PathVariable Long pid,
        @RequestParam(required = false) String diagnosis,
        @RequestParam(required = false) String prescription,
        @RequestParam(required = false) String testDone
    ){
        MedicalRecord updateRec=medicalRecordService.updateRecord(pid, diagnosis, prescription, testDone);
        return ResponseEntity.ok(updateRec);
    }

}
