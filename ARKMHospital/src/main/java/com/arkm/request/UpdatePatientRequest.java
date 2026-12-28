package com.arkm.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdatePatientRequest {
	
	private String pName;
	
	private Integer age;
	
	private String gender;
	
	private Long pPhone;
	
	private String pEmail;
	
	private String address;
	
	private String password;
}