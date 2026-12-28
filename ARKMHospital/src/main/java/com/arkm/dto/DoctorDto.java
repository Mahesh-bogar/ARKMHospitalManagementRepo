package com.arkm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDto {
	
	private Integer doctorId;
	
	private Integer adminId;
	
	private Integer deptId;
	
	private Long phone;
	
	private String dEmail;
	
	private String image;
	
	private String dName;
	
	private String status;
}