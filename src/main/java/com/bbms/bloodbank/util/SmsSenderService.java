package com.bbms.bloodbank.util;

import org.springframework.stereotype.Service;

@Service
public class SmsSenderService {
    public void sendOtpSms(String phone, String otp) {
        // Integrate with SMS provider if needed
        System.out.println("Sending OTP " + otp + " to phone " + phone);
    }
}
