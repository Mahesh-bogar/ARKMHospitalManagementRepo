package com.arkm.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.arkm.response.ApiResponse;

@RestControllerAdvice
public class GlobalHospitalException {

	@ExceptionHandler(exception = HospitalException.class)
	public ResponseEntity<?> globalhandler(HospitalException exception) {
		return new ResponseEntity<>(new ApiResponse<>(exception.getMessage(), null, exception.gethttpStatus()),exception.gethttpStatus());
	}

	@ExceptionHandler(exception = DataIntegrityViolationException.class)
	public ResponseEntity<?> databasehandler(DataIntegrityViolationException exception) {
		return new ResponseEntity<>(new ApiResponse<>("Duplicate data or related records prevent this operation.", null,HttpStatus.CONFLICT), HttpStatus.CONFLICT);
	}
}
