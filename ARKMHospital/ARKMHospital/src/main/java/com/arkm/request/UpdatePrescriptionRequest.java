package com.arkm.request;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdatePrescriptionRequest {

	private String disease;

	private String careInst;

	private String medicines;

	private LocalDateTime preDate;

	private Integer appointmentId;
}