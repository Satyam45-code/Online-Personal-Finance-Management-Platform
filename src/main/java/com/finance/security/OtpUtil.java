
package com.finance.security;

import java.security.SecureRandom;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Generates and verifies secure password-reset OTPs.
 */
public final class OtpUtil {

    private static final SecureRandom RANDOM = new SecureRandom();

    private OtpUtil() {
    }

    public static String generateOtp() {
        int number = RANDOM.nextInt(1_000_000);
        return String.format("%06d", number);
    }

    public static String hashOtp(String otp) {
        if (otp == null || !otp.matches("\\d{6}")) {
            throw new IllegalArgumentException("Invalid OTP format.");
        }

        return BCrypt.hashpw(otp, BCrypt.gensalt(10));
    }

    public static boolean verifyOtp(String otp, String hashedOtp) {
        if (otp == null || !otp.matches("\\d{6}")
                || hashedOtp == null) {
            return false;
        }

        try {
            return BCrypt.checkpw(otp, hashedOtp);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}
