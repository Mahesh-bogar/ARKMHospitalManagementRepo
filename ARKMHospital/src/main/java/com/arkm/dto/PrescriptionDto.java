package com.arkm.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PrescriptionDto {

	private Integer prescriptionId;

	private String disease;

	private String careInst;

	private String medicines;

	private LocalDate preDate;

	private Integer appointmentId;
}