package com.arkm.service;

import java.util.List;
import com.arkm.dto.DoctorDto;
import com.arkm.request.AddDoctorRequest;
import com.arkm.request.UpdateDoctorRequest;

public interface DoctorService {

	DoctorDto addDoctor(AddDoctorRequest request);

	List<DoctorDto> getAllDoctors();

	DoctorDto getDoctorById(Integer doctorId);

	DoctorDto updateDoctor(Integer doctorId, UpdateDoctorRequest request);

	void deleteDoctor(Integer doctorId);
}
