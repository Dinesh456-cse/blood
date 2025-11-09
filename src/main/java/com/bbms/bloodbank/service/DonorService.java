package com.bbms.bloodbank.service;


import com.bbms.bloodbank.entity.Donor;
import com.bbms.bloodbank.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorService {
    @Autowired
    private DonorRepository donorRepository;

    // ✅ Register a new donor
    public Donor registerDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    // ✅ Login (check email + password)
    public Donor login(String email, String password) {
        Donor donor = donorRepository.findByEmail(email).orElse(null);
        if (donor != null && donor.getPassword().equals(password)) {
            return donor;
        }
        return null;
    }

    // ✅ Get all donors
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    // ✅ Search by blood group
    public List<Donor> searchByBloodGroup(String bloodGroup) {
        return donorRepository.findByBloodGroupContainingIgnoreCase(bloodGroup);
    }

    // ✅ Search by location
    public List<Donor> searchByLocation(String location) {
        return donorRepository.findByLocationContainingIgnoreCase(location);
    }

    // ✅ Update availability
    public Donor updateAvailability(Long id, boolean available) {
        Donor donor = donorRepository.findById(id).orElse(null);
        if (donor != null) {
            donor.setAvailable(available);
            donorRepository.save(donor);
        }
        return donor;
    }
}
