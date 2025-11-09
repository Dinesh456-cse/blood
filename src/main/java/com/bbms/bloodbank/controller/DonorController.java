package com.bbms.bloodbank.controller;


import com.bbms.bloodbank.entity.Donor;
import com.bbms.bloodbank.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
@CrossOrigin(origins = "*")
public class DonorController {
    @Autowired
    private DonorService donorService;

    // ✅ Register new donor
    @PostMapping("/register")
    public ResponseEntity<Donor> registerDonor(@RequestBody Donor donor) {
        Donor saved = donorService.registerDonor(donor);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ✅ Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Donor loginRequest) {
        Donor donor = donorService.login(loginRequest.getEmail(), loginRequest.getPassword());
        if (donor != null) {
            return ResponseEntity.ok(donor);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
    }

    // ✅ Get all donors
    @GetMapping
    public List<Donor> getAllDonors() {
        return donorService.getAllDonors();
    }

    // ✅ Search by blood group
    @GetMapping("/search/bloodgroup")
    public List<Donor> findByBloodGroup(@RequestParam String bloodGroup) {
        return donorService.searchByBloodGroup(bloodGroup);
    }

    // ✅ Search by location
    @GetMapping("/search/location")
    public List<Donor> findByLocation(@RequestParam String location) {
        return donorService.searchByLocation(location);
    }

    // ✅ Update availability
    @PutMapping("/{id}/availability")
    public Donor updateAvailability(@PathVariable Long id, @RequestParam boolean available) {
        return donorService.updateAvailability(id, available);
    }
}

