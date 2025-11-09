package com.bbms.bloodbank.service;


import com.bbms.bloodbank.entity.Admin;
import com.bbms.bloodbank.entity.Donor;
import com.bbms.bloodbank.repository.AdminRepository;
import com.bbms.bloodbank.repository.DonorRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final AdminRepository adminRepository;
    private final DonorRepository donorRepository;

    public CustomUserDetailsService(AdminRepository adminRepository, DonorRepository donorRepository) {
        this.adminRepository = adminRepository;
        this.donorRepository = donorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // Try to find an admin
        Admin admin = adminRepository.findByUsername(username).orElse(null);
        if (admin != null) {
            return new User(admin.getUsername(), admin.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")));
        }

        // Try to find a donor
        Donor donor = donorRepository.findByEmail(username).orElse(null);
        if (donor != null) {
            return new User(donor.getEmail(), donor.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_DONOR")));
        }

        throw new UsernameNotFoundException("User not found: " + username);
    }



}
