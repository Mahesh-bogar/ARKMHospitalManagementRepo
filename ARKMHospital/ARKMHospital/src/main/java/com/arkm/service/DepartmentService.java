package com.arkm.service;

import java.util.List;
import com.arkm.dto.DepartmentDto;
import com.arkm.request.AddDepartmentRequest;
import com.arkm.request.UpdateDepartmentRequest;

public interface DepartmentService {

	DepartmentDto addDepartment(AddDepartmentRequest request);

	List<DepartmentDto> getAllDepartments();

	DepartmentDto getDepartmentById(Integer deptId);

	DepartmentDto updateDepartment(Integer deptId, UpdateDepartmentRequest request);

	void deleteDepartment(Integer deptId);
}
