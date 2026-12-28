package com.arkm.exception;

import org.springframework.http.HttpStatus;

public class HospitalException extends RuntimeException {

    private HttpStatus httpStatus;

    public HospitalException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public HttpStatus gethttpStatus() {
        return httpStatus;
    }
}
