package com.arkm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arkm.dto.DepartmentDto;
import com.arkm.request.AddDepartmentRequest;
import com.arkm.request.UpdateDepartmentRequest;
import com.arkm.response.ApiResponse;
import com.arkm.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @PostMapping("/add")
    public ResponseEntity<?> addDepartment(@RequestBody AddDepartmentRequest request) {
        DepartmentDto dto = service.addDepartment(request);
        return ResponseEntity.ok(new ApiResponse<>("Department Added Successfully!", dto, HttpStatus.OK));
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllDepartments() {
        List<DepartmentDto> list = service.getAllDepartments();
        return ResponseEntity.ok(new ApiResponse<>("All Departments!", list, HttpStatus.OK));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getDepartmentById(@PathVariable Integer id) {
        DepartmentDto dto = service.getDepartmentById(id);
        return ResponseEntity.ok(new ApiResponse<>("Selected Department!", dto, HttpStatus.OK));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateDepartment(@PathVariable Integer id, @RequestBody UpdateDepartmentRequest request) {
        DepartmentDto dto = service.updateDepartment(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Department Updated Successfully!", dto, HttpStatus.OK));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteDepartment(@PathVariable Integer id) {
        service.deleteDepartment(id);
        return ResponseEntity.ok(new ApiResponse<>("Department Deleted Successfully!", null, HttpStatus.OK));
    }
}
