package com.arkm.service;

import java.util.List;
import com.arkm.dto.AppointmentDto;
import com.arkm.request.AddAppointmentRequest;
import com.arkm.request.UpdateAppointmentRequest;

public interface AppointmentService {

	AppointmentDto addAppointment(AddAppointmentRequest request);

	List<AppointmentDto> getAllAppointments();

	AppointmentDto getAppointmentById(Integer appointmentId);

	AppointmentDto updateAppointment(Integer appointmentId, UpdateAppointmentRequest request);

	void deleteAppointment(Integer appointmentId);
}
