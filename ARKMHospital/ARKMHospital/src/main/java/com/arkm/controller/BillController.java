package com.arkm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arkm.dto.BillDto;
import com.arkm.request.AddBillRequest;
import com.arkm.request.UpdateBillRequest;
import com.arkm.response.ApiResponse;
import com.arkm.service.BillService;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService service;

    @PostMapping("/add")
    public ResponseEntity<?> addBill(@RequestBody AddBillRequest request) {
        BillDto dto = service.addBill(request);
        return ResponseEntity.ok(new ApiResponse<>("Bill Added Successfully!", dto, HttpStatus.OK));
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllBills() {
        List<BillDto> list = service.getAllBills();
        return ResponseEntity.ok(new ApiResponse<>("All Bills!", list, HttpStatus.OK));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<?> getBillById(@PathVariable Integer id) {
        BillDto dto = service.getBillById(id);
        return ResponseEntity.ok(new ApiResponse<>("Selected Bill!", dto, HttpStatus.OK));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBill(@PathVariable Integer id, @RequestBody UpdateBillRequest request) {
        BillDto dto = service.updateBill(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Bill Updated Successfully!", dto, HttpStatus.OK));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBill(@PathVariable Integer id) {
        service.deleteBill(id);
        return ResponseEntity.ok(new ApiResponse<>("Bill Deleted Successfully!", null, HttpStatus.OK));
    }
}
