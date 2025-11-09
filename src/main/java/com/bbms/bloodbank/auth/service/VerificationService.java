package com.bbms.bloodbank.auth.service;

import com.bbms.bloodbank.auth.repository.UserCredentialsRepository;
import com.bbms.bloodbank.util.EmailSenderService;
import com.bbms.bloodbank.util.OtpGenerator;
import org.springframework.stereotype.Service;

@Service
public class VerificationService {
    private final UserCredentialsRepository userRepo;
    private final EmailSenderService emailSender;

    public VerificationService(UserCredentialsRepository userRepo, EmailSenderService emailSender) {
        this.userRepo = userRepo;
        this.emailSender = emailSender;
    }

    public void resendOtp(String email) {
        var user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        String otp = OtpGenerator.generateOtp(6);
        user.setOtp(otp);
        userRepo.save(user);
        emailSender.sendOtpEmail(email, otp);
    }

}
