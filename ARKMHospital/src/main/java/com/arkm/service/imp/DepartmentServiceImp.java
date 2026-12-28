package com.arkm.service.imp;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.arkm.dto.DepartmentDto;
import com.arkm.entity.Department;
import com.arkm.exception.HospitalException;
import com.arkm.repository.DepartmentRepo;
import com.arkm.request.AddDepartmentRequest;
import com.arkm.request.UpdateDepartmentRequest;
import com.arkm.service.DepartmentService;

@Service
public class DepartmentServiceImp implements DepartmentService {

    @Autowired
    private DepartmentRepo repo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public DepartmentDto addDepartment(AddDepartmentRequest request) {
        Department entity = mapper.map(request, Department.class);
        entity = repo.save(entity);
        return mapper.map(entity, DepartmentDto.class);
    }

    @Override
    public List<DepartmentDto> getAllDepartments() {
        return repo.findAll().stream()
                .map(entity -> mapper.map(entity, DepartmentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentDto getDepartmentById(Integer deptId) {
        Department entity = repo.findById(deptId).orElseThrow(() -> new HospitalException("Department Not Found!", HttpStatus.NOT_FOUND));
        return mapper.map(entity, DepartmentDto.class);
    }

    @Override
    public DepartmentDto updateDepartment(Integer deptId, UpdateDepartmentRequest request) {
        Department entity = repo.findById(deptId).orElseThrow(() -> new HospitalException("Department Not Found!", HttpStatus.NOT_FOUND));
        mapper.map(request, entity);
        entity = repo.save(entity);
        return mapper.map(entity, DepartmentDto.class);
    }

    @Override
    public void deleteDepartment(Integer deptId) {
        Department entity = repo.findById(deptId).orElseThrow(() -> new HospitalException("Department Not Found!", HttpStatus.NOT_FOUND));
        repo.delete(entity);
    }
}
