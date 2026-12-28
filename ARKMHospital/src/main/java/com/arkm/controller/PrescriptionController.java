package com.arkm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arkm.dto.PrescriptionDto;
import com.arkm.request.AddPrescriptionRequest;
import com.arkm.request.UpdatePrescriptionRequest;
import com.arkm.response.ApiResponse;
import com.arkm.service.PrescriptionService;

@RestController
@RequestMapping("/prescription")
public class PrescriptionController {

    @Autowired
    private PrescriptionService service;

    @PostMapping("/add")
    public ResponseEntity<?> addPrescription(@RequestBody AddPrescriptionRequest request) {
        PrescriptionDto dto = service.addPrescription(request);
        return ResponseEntity.ok(new ApiResponse<>("Prescription Added Successfully!", dto, HttpStatus.OK));
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllPrescriptions() {
        List<PrescriptionDto> list = service.getAllPrescriptions();
        return ResponseEntity.ok(new ApiResponse<>("All Prescriptions!", list, HttpStatus.OK));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getPrescriptionById(@PathVariable Integer id) {
        PrescriptionDto dto = service.getPrescriptionById(id);
        return ResponseEntity.ok(new ApiResponse<>("Selected Prescription!", dto, HttpStatus.OK));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePrescription(@PathVariable Integer id, @RequestBody UpdatePrescriptionRequest request) {
        PrescriptionDto dto = service.updatePrescription(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Prescription Updated Successfully!", dto, HttpStatus.OK));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePrescription(@PathVariable Integer id) {
        service.deletePrescription(id);
        return ResponseEntity.ok(new ApiResponse<>("Prescription Deleted Successfully!", null, HttpStatus.OK));
    }
}
