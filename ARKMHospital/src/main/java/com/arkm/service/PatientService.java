package com.arkm.service;

import java.util.List;
import com.arkm.dto.PatientDto;
import com.arkm.request.AddPatientRequest;
import com.arkm.request.UpdatePatientRequest;

public interface PatientService {

	PatientDto addPatient(AddPatientRequest request);

	List<PatientDto> getAllPatients();

	PatientDto getPatientById(Integer patientId);

	PatientDto updatePatient(Integer patientId, UpdatePatientRequest request);

	void deletePatient(Integer patientId);
}
