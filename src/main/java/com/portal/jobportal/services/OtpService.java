package com.portal.jobportal.services;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {

    private final Map<String, OtpData> otpStore = new ConcurrentHashMap<>();
    private final SecureRandom random = new SecureRandom();

    private static final int OTP_LENGTH = 6;
    private static final int EXPIRY_MINUTES = 5;

    public String generateOtp(String email) {
        String otp = String.format("%06d", random.nextInt(999999));
        otpStore.put(email, new OtpData(otp, LocalDateTime.now().plusMinutes(EXPIRY_MINUTES)));
        return otp;
    }

    public boolean validateOtp(String email, String otp) {
        OtpData data = otpStore.get(email);
        if (data == null) return false;
        if (LocalDateTime.now().isAfter(data.expiryTime)) {
            otpStore.remove(email);
            return false;
        }
        if (data.otp.equals(otp)) {
            otpStore.remove(email);
            return true;
        }
        return false;
    }

    public void removeOtp(String email) {
        otpStore.remove(email);
    }

    private static class OtpData {
        final String otp;
        final LocalDateTime expiryTime;

        OtpData(String otp, LocalDateTime expiryTime) {
            this.otp = otp;
            this.expiryTime = expiryTime;
        }
    }
}
