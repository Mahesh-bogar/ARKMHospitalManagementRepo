package com.arkm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arkm.dto.DoctorDto;
import com.arkm.request.AddDoctorRequest;
import com.arkm.request.UpdateDoctorRequest;
import com.arkm.response.ApiResponse;
import com.arkm.service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @PostMapping("/add")
    public ResponseEntity<?> addDoctor(@RequestBody AddDoctorRequest request) {
        DoctorDto dto = service.addDoctor(request);
        return ResponseEntity.ok(new ApiResponse<>("Doctor Added Successfully!", dto, HttpStatus.OK));
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllDoctors() {
        List<DoctorDto> list = service.getAllDoctors();
        return ResponseEntity.ok(new ApiResponse<>("All Doctors!", list, HttpStatus.OK));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable Integer id) {
        DoctorDto dto = service.getDoctorById(id);
        return ResponseEntity.ok(new ApiResponse<>("Selected Doctor!", dto, HttpStatus.OK));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateDoctor(@PathVariable Integer id, @RequestBody UpdateDoctorRequest request) {
        DoctorDto dto = service.updateDoctor(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Doctor Updated Successfully!", dto, HttpStatus.OK));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteDoctor(@PathVariable Integer id) {
        service.deleteDoctor(id);
        return ResponseEntity.ok(new ApiResponse<>("Doctor Deleted Successfully!", null, HttpStatus.OK));
    }
}
