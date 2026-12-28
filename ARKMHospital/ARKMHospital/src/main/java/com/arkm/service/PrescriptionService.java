package com.arkm.service;

import java.util.List;
import com.arkm.dto.PrescriptionDto;
import com.arkm.request.AddPrescriptionRequest;
import com.arkm.request.UpdatePrescriptionRequest;

public interface PrescriptionService {

	PrescriptionDto addPrescription(AddPrescriptionRequest request);

	List<PrescriptionDto> getAllPrescriptions();

	PrescriptionDto getPrescriptionById(Integer prescriptionId);

	PrescriptionDto updatePrescription(Integer prescriptionId, UpdatePrescriptionRequest request);

	void deletePrescription(Integer prescriptionId);
}
