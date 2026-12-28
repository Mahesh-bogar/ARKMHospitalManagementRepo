package com.arkm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientDto {

	private Integer patientId;

	private String pName;

	private Integer age;

	private String gender;

	private Long pPhone;

	private String pEmail;

	private String address;
}