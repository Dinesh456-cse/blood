package com.bbms.bloodbank.service;

import com.bbms.bloodbank.dto.shared.BasicUserInfoDto;
import com.bbms.bloodbank.entity.Admin;
import com.bbms.bloodbank.exception.ResourceNotFoundException;
import com.bbms.bloodbank.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public List<BasicUserInfoDto> getAllAdmins() {
        return adminRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public BasicUserInfoDto getAdminById(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with ID: " + id));
        return mapToDto(admin);
    }

    public BasicUserInfoDto createAdmin(BasicUserInfoDto dto) {
        Admin admin = new Admin();
        admin.setFullName(dto.getFullName());
        admin.setEmail(dto.getEmail());
        admin.setPhone(dto.getPhone());
        adminRepository.save(admin);
        return mapToDto(admin);
    }

    public BasicUserInfoDto updateAdmin(Long id, BasicUserInfoDto dto) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with ID: " + id));
        admin.setFullName(dto.getFullName());
        admin.setEmail(dto.getEmail());
        admin.setPhone(dto.getPhone());
        adminRepository.save(admin);
        return mapToDto(admin);
    }

    public void deleteAdmin(Long id) {
        if (!adminRepository.existsById(id)) {
            throw new ResourceNotFoundException("Admin not found with ID: " + id);
        }
        adminRepository.deleteById(id);
    }

    private BasicUserInfoDto mapToDto(Admin admin) {
        return new BasicUserInfoDto(admin.getId(), admin.getFullName(), admin.getEmail(), admin.getPhone());
    }
}