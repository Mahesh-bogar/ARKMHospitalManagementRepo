package com.arkm.service.imp;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.arkm.dto.PatientDto;
import com.arkm.entity.Patient;
import com.arkm.exception.HospitalException;
import com.arkm.repository.PatientRepo;
import com.arkm.request.AddPatientRequest;
import com.arkm.request.UpdatePatientRequest;
import com.arkm.service.PatientService;

@Service
public class PatientServiceImp implements PatientService {

    @Autowired
    private PatientRepo repo;

    @Autowired
    private ModelMapper mapper;
    @Override
    public PatientDto addPatient(AddPatientRequest request) {
        Patient entity = mapper.map(request, Patient.class);
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            entity.setPassword(request.getPassword());
        }
        entity = repo.save(entity);
        return mapper.map(entity, PatientDto.class);
    }

    @Override
    public List<PatientDto> getAllPatients() {
        return repo.findAll().stream()
                .map(entity -> mapper.map(entity, PatientDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PatientDto getPatientById(Integer patientId) {
        Patient entity = repo.findById(patientId).orElseThrow(() -> new HospitalException("Patient Not Found!", HttpStatus.NOT_FOUND));
        return mapper.map(entity, PatientDto.class);
    }

    @Override
    public PatientDto updatePatient(Integer patientId, UpdatePatientRequest request) {
        Patient entity = repo.findById(patientId).orElseThrow(() -> new HospitalException("Patient Not Found!", HttpStatus.NOT_FOUND));
        String oldPassword = entity.getPassword();
        mapper.map(request, entity);
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            entity.setPassword(oldPassword);
        } else {
            entity.setPassword(request.getPassword());
        }
        entity = repo.save(entity);
        return mapper.map(entity, PatientDto.class);
    }

    @Override
    public void deletePatient(Integer patientId) {
        Patient entity = repo.findById(patientId).orElseThrow(() -> new HospitalException("Patient Not Found!", HttpStatus.NOT_FOUND));
        repo.delete(entity);
    }
}
