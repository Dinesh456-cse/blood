package com.bbms.bloodbank.service;


import com.bbms.bloodbank.entity.Hospital;
import com.bbms.bloodbank.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomHospitalDetailsService implements UserDetailsService {
    @Autowired
    private HospitalRepository hospitalRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Hospital hospital = hospitalRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Hospital not found with email: " + email));

        return User.builder()
                .username(hospital.getEmail())
                .password(hospital.getPassword())
                .roles("HOSPITAL")
                .build();
    }
}
