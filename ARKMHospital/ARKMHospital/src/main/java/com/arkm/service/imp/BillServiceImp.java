package com.arkm.service.imp;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.arkm.dto.BillDto;
import com.arkm.entity.Bill;
import com.arkm.exception.HospitalException;
import com.arkm.repository.BillRepo;
import com.arkm.request.AddBillRequest;
import com.arkm.request.UpdateBillRequest;
import com.arkm.service.BillService;

@Service
public class BillServiceImp implements BillService {

    @Autowired
    private BillRepo repo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public BillDto addBill(AddBillRequest request) {
        Bill entity = mapper.map(request, Bill.class);
        entity = repo.save(entity);
        return mapper.map(entity, BillDto.class);
    }

    @Override
    public List<BillDto> getAllBills() {
        return repo.findAll().stream()
                .map(entity -> mapper.map(entity, BillDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public BillDto getBillById(Integer billId) {
        Bill entity = repo.findById(billId).orElseThrow(() -> new HospitalException("Bill Not Found!", HttpStatus.NOT_FOUND));
        return mapper.map(entity, BillDto.class);
    }

    @Override
    public BillDto updateBill(Integer billId, UpdateBillRequest request) {
        Bill entity = repo.findById(billId).orElseThrow(() -> new HospitalException("Bill Not Found!", HttpStatus.NOT_FOUND));
        mapper.map(request, entity);
        entity = repo.save(entity);
        return mapper.map(entity, BillDto.class);
    }

    @Override
    public void deleteBill(Integer billId) {
        Bill entity = repo.findById(billId).orElseThrow(() -> new HospitalException("Bill Not Found!", HttpStatus.NOT_FOUND));
        repo.delete(entity);
    }
}
