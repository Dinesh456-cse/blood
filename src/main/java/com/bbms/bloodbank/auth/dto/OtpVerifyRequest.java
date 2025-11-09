package com.bbms.bloodbank.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data  // Generates getters, setters, toString, equals, hashCode automatically
@AllArgsConstructor
@NoArgsConstructor
public class OtpVerifyRequest {
    private String email;
    private String otp;
}
