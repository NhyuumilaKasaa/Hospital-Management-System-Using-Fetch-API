package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Bill;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patient;
import com.HospitalManagementSystem.HospitalManagementSystem.Dto.BillDto;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.BillRepository;

import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.BillService;

@RestController
public class BillController {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private BillService billService;

    // Using fetch api.
    @PostMapping("/bill")
    public ResponseEntity<Bill> submitBill(@RequestBody BillDto dto) {
        
        Patient patient = patientRepository.findByPid(dto.getPid());

        Bill bill = new Bill();
        bill.setPid(patient);
        bill.setTotalAmount(dto.getTotalAmount());
        bill.setPaidStatus(dto.getPaidStatus());
        bill.setPaidDate(dto.getPaidDate());

        Bill saved = billRepository.save(bill);
        return ResponseEntity.ok(saved);
    }

    // Find bill by patient ID.
    @GetMapping("/bill/{pid}")
    public ResponseEntity<List<Bill>> getBillByPid(@PathVariable Long pid)
    {
        List<Bill> bills = billService.getBillByPid(pid);
        return ResponseEntity.ok(bills);
    }
}
