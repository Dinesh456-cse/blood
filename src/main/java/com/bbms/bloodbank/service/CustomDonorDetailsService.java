package com.bbms.bloodbank.service;

import com.bbms.bloodbank.entity.Donor;
import com.bbms.bloodbank.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomDonorDetailsService implements UserDetailsService {
    @Autowired
    private DonorRepository donorRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Donor donor = donorRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Donor not found with email: " + email));

        return User.builder()
                .username(donor.getEmail())
                .password(donor.getPassword()) // must be encoded with BCrypt
                .roles("DONOR")
                .build();
    }
}
