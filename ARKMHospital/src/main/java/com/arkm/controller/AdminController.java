package com.arkm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arkm.dto.AdminDto;
import com.arkm.request.AddAdminRequest;
import com.arkm.request.UpdateAdminRequest;
import com.arkm.response.ApiResponse;
import com.arkm.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService service;

    @PostMapping("/add")
    public ResponseEntity<?> addAdmin(@RequestBody AddAdminRequest request) {
        AdminDto dto = service.addAdmin(request);
        return ResponseEntity.ok(new ApiResponse<>("Admin Added Successfully!", dto, HttpStatus.OK));
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllAdmins() {
        List<AdminDto> list = service.getAllAdmins();
        return ResponseEntity.ok(new ApiResponse<>("All Admins!", list, HttpStatus.OK));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getAdminById(@PathVariable Integer id) {
        AdminDto dto = service.getAdminById(id);
        return ResponseEntity.ok(new ApiResponse<>("Selected Admin!", dto, HttpStatus.OK));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAdmin(@PathVariable Integer id, @RequestBody UpdateAdminRequest request) {
        AdminDto dto = service.updateAdmin(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Admin Updated Successfully!", dto, HttpStatus.OK));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAdmin(@PathVariable Integer id) {
        service.deleteAdmin(id);
        return ResponseEntity.ok(new ApiResponse<>("Admin Deleted Successfully!", null, HttpStatus.OK));
    }
}
