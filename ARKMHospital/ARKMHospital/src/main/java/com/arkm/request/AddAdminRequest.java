package com.arkm.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddAdminRequest {
	
	private String name;
	
	private String email;
	
	private String password;
}