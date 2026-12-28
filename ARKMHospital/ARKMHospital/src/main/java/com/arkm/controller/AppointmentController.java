package com.arkm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.arkm.dto.AppointmentDto;
import com.arkm.request.AddAppointmentRequest;
import com.arkm.request.UpdateAppointmentRequest;
import com.arkm.response.ApiResponse;
import com.arkm.service.AppointmentService;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @PostMapping("/add")
    public ResponseEntity<?> addAppointment(@RequestBody AddAppointmentRequest request) {
        AppointmentDto dto = service.addAppointment(request);
        return ResponseEntity.ok(new ApiResponse<>("Appointment Added Successfully!", dto, HttpStatus.OK));
    }

    @GetMapping("/getAll")
    public List<AppointmentDto> getAllAppointments() {
        List<AppointmentDto> list = service.getAllAppointments();
        return list;
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getAppointmentById(@PathVariable Integer id) {
        AppointmentDto dto = service.getAppointmentById(id);
        return ResponseEntity.ok(new ApiResponse<>("Selected Appointment!", dto, HttpStatus.OK));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAppointment(@PathVariable Integer id, @RequestBody UpdateAppointmentRequest request) {
        AppointmentDto dto = service.updateAppointment(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Appointment Updated Successfully!", dto, HttpStatus.OK));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAppointment(@PathVariable Integer id) {
        service.deleteAppointment(id);
        return ResponseEntity.ok(new ApiResponse<>("Appointment Deleted Successfully!", null, HttpStatus.OK));
    }
}
