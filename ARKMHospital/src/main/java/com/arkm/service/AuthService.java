package com.arkm.service;

import com.arkm.request.LoginRequest;
import com.arkm.request.PatientRegisterRequest;
import com.arkm.response.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    String registerPatient(PatientRegisterRequest request);

}
