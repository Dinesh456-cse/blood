package com.bbms.bloodbank.service;


import com.bbms.bloodbank.entity.Hospital;
import com.bbms.bloodbank.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalService {
    @Autowired
    private HospitalRepository hospitalRepository;

    // ✅ Register new hospital
    public Hospital registerHospital(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    // ✅ Login
    public Hospital login(String email, String password) {
        Hospital hospital = hospitalRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Hospital not found with email: " + email));
        if (hospital != null && hospital.getPassword().equals(password)) {
            return hospital;
        }
        return null;
    }

    // ✅ Get all hospitals
    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }
}
