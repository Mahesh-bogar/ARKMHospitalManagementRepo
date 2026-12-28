
package com.arkm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arkm.request.LoginRequest;
import com.arkm.request.PatientRegisterRequest;
import com.arkm.response.LoginResponse;
import com.arkm.service.AuthService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

	@Autowired
	private AuthService authService;

	// Admin and Patient Login
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
		LoginResponse response = authService.login(request);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// Patient Registration
	@PostMapping("/register")
	public ResponseEntity<String> registerPatient(@RequestBody PatientRegisterRequest request) {
		String response = authService.registerPatient(request);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
}
