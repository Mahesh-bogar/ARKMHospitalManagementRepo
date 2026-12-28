package com.arkm.service.imp;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.arkm.dto.PrescriptionDto;
import com.arkm.entity.Prescription;
import com.arkm.exception.HospitalException;
import com.arkm.repository.PrescriptionRepo;
import com.arkm.request.AddPrescriptionRequest;
import com.arkm.request.UpdatePrescriptionRequest;
import com.arkm.service.PrescriptionService;

@Service
public class PrescriptionServiceImp implements PrescriptionService {

    @Autowired
    private PrescriptionRepo repo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public PrescriptionDto addPrescription(AddPrescriptionRequest request) {
        Prescription entity = mapper.map(request, Prescription.class);
        entity = repo.save(entity);
        return mapper.map(entity, PrescriptionDto.class);
    }

    @Override
    public List<PrescriptionDto> getAllPrescriptions() {
        return repo.findAll().stream()
                .map(entity -> mapper.map(entity, PrescriptionDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PrescriptionDto getPrescriptionById(Integer prescriptionId) {
        Prescription entity = repo.findById(prescriptionId).orElseThrow(() -> new HospitalException("Prescription Not Found!", HttpStatus.NOT_FOUND));
        return mapper.map(entity, PrescriptionDto.class);
    }

    @Override
    public PrescriptionDto updatePrescription(Integer prescriptionId, UpdatePrescriptionRequest request) {
        Prescription entity = repo.findById(prescriptionId).orElseThrow(() -> new HospitalException("Prescription Not Found!", HttpStatus.NOT_FOUND));
        mapper.map(request, entity);
        entity = repo.save(entity);
        return mapper.map(entity, PrescriptionDto.class);
    }

    @Override
    public void deletePrescription(Integer prescriptionId) {
        Prescription entity = repo.findById(prescriptionId).orElseThrow(() -> new HospitalException("Prescription Not Found!", HttpStatus.NOT_FOUND));
        repo.delete(entity);
    }
}
