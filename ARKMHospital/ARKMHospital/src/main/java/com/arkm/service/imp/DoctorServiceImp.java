package com.arkm.service.imp;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.arkm.dto.DoctorDto;
import com.arkm.entity.Doctor;
import com.arkm.exception.HospitalException;
import com.arkm.repository.DoctorRepo;
import com.arkm.request.AddDoctorRequest;
import com.arkm.request.UpdateDoctorRequest;
import com.arkm.service.DoctorService;

@Service
public class DoctorServiceImp implements DoctorService {

    @Autowired
    private DoctorRepo repo;

    @Autowired
    private ModelMapper mapper;
    @Override
    public DoctorDto addDoctor(AddDoctorRequest request) {
        Doctor entity = mapper.map(request, Doctor.class);
        entity.setDEmail(entity.getDEmail().trim().toLowerCase());
        entity.setPassword(request.getPassword());
        entity = repo.save(entity);
        return mapper.map(entity, DoctorDto.class);
    }

    @Override
    public List<DoctorDto> getAllDoctors() {
        return repo.findAll().stream()
                .map(entity -> mapper.map(entity, DoctorDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public DoctorDto getDoctorById(Integer doctorId) {
        Doctor entity = repo.findById(doctorId)
                .orElseThrow(() -> new HospitalException("Doctor Not Found!", HttpStatus.NOT_FOUND));
        return mapper.map(entity, DoctorDto.class);
    }

    @Override
    public DoctorDto updateDoctor(Integer doctorId, UpdateDoctorRequest request) {
        Doctor entity = repo.findById(doctorId).orElseThrow(() -> new HospitalException("Doctor Not Found!", HttpStatus.NOT_FOUND));
        String oldPassword = entity.getPassword();
        mapper.map(request, entity);
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            entity.setPassword(oldPassword);
        } else {
            entity.setPassword(request.getPassword());
        }
        entity = repo.save(entity);
        return mapper.map(entity, DoctorDto.class);
    }

    @Override
    public void deleteDoctor(Integer doctorId) {
        Doctor entity = repo.findById(doctorId).orElseThrow(() -> new HospitalException("Doctor Not Found!", HttpStatus.NOT_FOUND));
        repo.delete(entity);
    }
}
