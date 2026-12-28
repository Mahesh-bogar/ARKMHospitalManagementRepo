package com.arkm.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentDto {
	
	private Integer appointmentId;
	
	private LocalDate appDate;
	
	private LocalTime appTime;
	
	private String status;
	
	private Integer patientId;
	
	private Integer doctorId;
}