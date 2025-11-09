package com.bbms.bloodbank.controller;

import com.bbms.bloodbank.entity.Hospital;
import com.bbms.bloodbank.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/hospitals")
@CrossOrigin(origins = "*")
public class HospitalController {
    @Autowired
    private HospitalService hospitalService;

    // Register new hospital
    @PostMapping("/register")
    public Hospital register(@RequestBody Hospital hospital) {
        return hospitalService.registerHospital(hospital);
    }

    // Login
    @PostMapping("/login")
    public Hospital login(@RequestParam String email, @RequestParam String password) {
        return hospitalService.login(email, password);
    }

    // Get all hospitals
    @GetMapping
    public List<Hospital> getAll() {
        return hospitalService.getAllHospitals();
    }
}
