package com.arkm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arkm.dto.PatientDto;
import com.arkm.request.AddPatientRequest;
import com.arkm.request.UpdatePatientRequest;
import com.arkm.response.ApiResponse;
import com.arkm.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientService service;

    @PostMapping("/add")
    public ResponseEntity<?> addPatient(@RequestBody AddPatientRequest request) {
        PatientDto dto = service.addPatient(request);
        return ResponseEntity.ok(new ApiResponse<>("Patient Added Successfully!", dto, HttpStatus.OK));
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllPatients() {
        List<PatientDto> list = service.getAllPatients();
        return ResponseEntity.ok(new ApiResponse<>("All Patients!", list, HttpStatus.OK));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getPatientById(@PathVariable Integer id) {
        PatientDto dto = service.getPatientById(id);
        return ResponseEntity.ok(new ApiResponse<>("Selected Patient!", dto, HttpStatus.OK));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePatient(@PathVariable Integer id, @RequestBody UpdatePatientRequest request) {
        PatientDto dto = service.updatePatient(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Patient Updated Successfully!", dto, HttpStatus.OK));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePatient(@PathVariable Integer id) {
        service.deletePatient(id);
        return ResponseEntity.ok(new ApiResponse<>("Patient Deleted Successfully!", null, HttpStatus.OK));
    }
}
