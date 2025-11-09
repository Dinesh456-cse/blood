package com.bbms.bloodbank.auth.service;

import com.bbms.bloodbank.auth.dto.*;
import com.bbms.bloodbank.auth.model.Role;
import com.bbms.bloodbank.auth.repository.UserCredentialsRepository;
import com.bbms.bloodbank.jwt.JwtUtil;
import com.bbms.bloodbank.util.EmailSenderService;
import com.bbms.bloodbank.util.OtpGenerator;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserCredentialsRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final EmailSenderService emailSender;

    public AuthService(UserCredentialsRepository userRepo,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authManager,
                       JwtUtil jwtUtil,
                       EmailSenderService emailSender) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.emailSender = emailSender;
    }

    // Registration with OTP
    public void registerUser(RegisterRequest request) {
        if(userRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        String encodedPass = passwordEncoder.encode(request.getPassword());
        String otp = OtpGenerator.generateOtp(6);

        var user = userRepo.save(
                new com.bbms.bloodbank.auth.model.UserCredentials(
                        request.getFullName(),
                        request.getEmail(),
                        encodedPass,
                        request.getPhone(),
                        Role.valueOf(request.getRole().toUpperCase()),
                        false,
                        otp
                )
        );

        emailSender.sendOtpEmail(request.getEmail(), otp);
    }

    // Verify OTP
    public void verifyOtp(OtpVerifyRequest request) {
        var userOpt = userRepo.findByEmail(request.getEmail());

        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        var user = userOpt.get();

        if (user.getOtp() == null) {
            throw new RuntimeException("OTP already verified or not generated");
        }

        if (!user.getOtp().equals(request.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        // OTP matches
        user.setVerified(true);
        user.setOtp(null); // clear OTP after verification
        userRepo.save(user);
    }


    // Login
    public AuthResponse login(AuthRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        var user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!user.isVerified()) {
            throw new RuntimeException("User not verified");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        return new AuthResponse(token, user.getRole().name(), user.getEmail());
    }

}
