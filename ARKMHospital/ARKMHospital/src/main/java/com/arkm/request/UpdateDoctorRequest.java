package com.arkm.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateDoctorRequest {

	private Integer adminId;
	
	private Integer deptId;
	
	private Long phone;
	
	private String dEmail;
	
	private String password;
	
	private String image;
	
	private String dName;
	
	private String status;
}