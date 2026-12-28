package com.arkm.service.imp;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.arkm.dto.AppointmentDto;
import com.arkm.entity.Appointment;
import com.arkm.entity.Doctor;
import com.arkm.entity.Patient;
import com.arkm.exception.HospitalException;
import com.arkm.repository.AppointmentRepo;
import com.arkm.repository.DoctorRepo;
import com.arkm.repository.PatientRepo;
import com.arkm.request.AddAppointmentRequest;
import com.arkm.request.UpdateAppointmentRequest;
import com.arkm.service.AppointmentService;

@Service
public class AppointmentServiceImp implements AppointmentService {

	@Autowired
	private PatientRepo patientRepo;

	@Autowired
	private DoctorRepo doctorRepo;

	@Autowired
	private AppointmentRepo repo;

	@Autowired
	private ModelMapper mapper;

	@Override
	public AppointmentDto addAppointment(AddAppointmentRequest request) {

		Patient patient = patientRepo.findById(request.getPatientId()).orElseThrow(() -> new HospitalException("Patient Not Found", HttpStatus.NOT_FOUND));

		Doctor doctor = doctorRepo.findById(request.getDoctorId()).orElseThrow(() -> new HospitalException("Doctor Not Found", HttpStatus.NOT_FOUND));

		Appointment appointment = new Appointment();

		appointment.setAppDate(request.getAppDate());
		appointment.setAppTime(request.getAppTime());
		appointment.setStatus(request.getStatus());
		appointment.setPatient(patient);
		appointment.setDoctor(doctor);

		Appointment savedAppointment = repo.save(appointment);

		return mapper.map(savedAppointment, AppointmentDto.class);
	}

	@Override
	public List<AppointmentDto> getAllAppointments() {
		return repo.findAll().stream().map(entity -> mapper.map(entity, AppointmentDto.class))
				.collect(Collectors.toList());
	}

	@Override
	public AppointmentDto getAppointmentById(Integer appointmentId) {
		Appointment entity = repo.findById(appointmentId)
				.orElseThrow(() -> new HospitalException("Appointment Not Found!", HttpStatus.NOT_FOUND));
		return mapper.map(entity, AppointmentDto.class);
	}

	@Override
	public AppointmentDto updateAppointment(Integer appointmentId, UpdateAppointmentRequest request) {
		Appointment entity = repo.findById(appointmentId)
				.orElseThrow(() -> new HospitalException("Appointment Not Found!", HttpStatus.NOT_FOUND));
		mapper.map(request, entity);
		entity = repo.save(entity);
		return mapper.map(entity, AppointmentDto.class);
	}

	@Override
	public void deleteAppointment(Integer appointmentId) {
		Appointment entity = repo.findById(appointmentId)
				.orElseThrow(() -> new HospitalException("Appointment Not Found!", HttpStatus.NOT_FOUND));
		repo.delete(entity);
	}
}
