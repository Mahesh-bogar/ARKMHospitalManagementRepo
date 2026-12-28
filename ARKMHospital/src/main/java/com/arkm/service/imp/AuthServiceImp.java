package com.arkm.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.arkm.entity.Admin;
import com.arkm.entity.Doctor;
import com.arkm.entity.Patient;
import com.arkm.exception.HospitalException;
import com.arkm.repository.AdminRepo;
import com.arkm.repository.PatientRepo;
import com.arkm.repository.DoctorRepo;
import com.arkm.request.LoginRequest;
import com.arkm.request.PatientRegisterRequest;
import com.arkm.response.LoginResponse;
import com.arkm.service.AuthService;

@Service
public class AuthServiceImp implements AuthService {

    @Autowired
    private AdminRepo adminRepo;

    @Autowired
    private PatientRepo patientRepo;

    @Autowired
    private DoctorRepo doctorRepo;

    @Override
    public LoginResponse login(LoginRequest request) {

        if (request.getEmail() == null || request.getEmail().isBlank() || request.getPassword() == null || request.getPassword().isBlank()) {
            throw new HospitalException("Email and Password are required", HttpStatus.BAD_REQUEST);
        }

        String email = request.getEmail().trim().toLowerCase();
        
        Admin admin = adminRepo.findByEmail(email).orElse(null);
        if (admin != null && request.getPassword().equals(admin.getPassword())) {
            return new LoginResponse(admin.getAdminId(), admin.getName(), email, "ADMIN");
        }

        Doctor doctor = doctorRepo.findByDEmail(email).orElse(null);
        if (doctor != null && request.getPassword().equals(doctor.getPassword())) {
            return new LoginResponse(doctor.getDoctorId(), doctor.getDName(), email, "DOCTOR");
        }

        Patient patient = patientRepo.findByPEmail(email).orElse(null);
        if (patient != null && request.getPassword().equals(patient.getPassword())) {
            return new LoginResponse(patient.getPatientId(), patient.getPName(), email, "PATIENT");
        }

        throw new HospitalException("Invalid Email or Password", HttpStatus.UNAUTHORIZED);
    }

    @Override
    public String registerPatient(PatientRegisterRequest request) {

        if (request.getPName() == null || request.getPName().isBlank() || request.getPEmail() == null || request.getPEmail().isBlank() || request.getPassword() == null || request.getPassword().length() < 8) {
            throw new HospitalException("Name, Email and a password of at least 8 characters are required", HttpStatus.BAD_REQUEST);
        }

        String email = request.getPEmail().trim().toLowerCase();

        if (adminRepo.findByEmail(email).isPresent() || patientRepo.findByPEmail(email).isPresent() || doctorRepo.findByDEmail(email).isPresent()) {
            throw new HospitalException("Email Already Registered", HttpStatus.CONFLICT);
        }

        Patient patient = new Patient();
        patient.setPName(request.getPName().trim());
        patient.setAge(request.getAge());
        patient.setGender(request.getGender());
        patient.setPPhone(request.getPPhone());
        patient.setPEmail(email);
        patient.setAddress(request.getAddress());
        patient.setPassword(request.getPassword());
        patientRepo.save(patient);
        return "Patient Registered Successfully";
    }
}
