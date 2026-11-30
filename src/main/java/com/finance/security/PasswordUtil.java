package com.finance.security;

import org.mindrot.jbcrypt.BCrypt;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/** Hashes passwords with BCrypt and supports one-time upgrade of legacy plaintext rows. */
public final class PasswordUtil {
    private static final String BCRYPT_PATTERN = "^\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}$";

    private PasswordUtil() { }

    public static String hash(String password) {
        validateNewPassword(password);
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    public static boolean matches(String password, String hash) {
        if (password == null || !isBcryptHash(hash)
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            return false;
        }
        try {
            return BCrypt.checkpw(password, hash);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    /** Identifies old rows from the original project; never treats a BCrypt hash as plaintext. */
    public static boolean matchesLegacyPlaintext(String suppliedPassword, String storedValue) {
        if (suppliedPassword == null || storedValue == null || isBcryptHash(storedValue)) {
            return false;
        }
        return MessageDigest.isEqual(
                suppliedPassword.getBytes(StandardCharsets.UTF_8),
                storedValue.getBytes(StandardCharsets.UTF_8));
    }

    public static boolean isBcryptHash(String value) {
        return value != null && value.matches(BCRYPT_PATTERN);
    }

    private static void validateNewPassword(String password) {
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must contain at least 8 characters.");
        }
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Password must not exceed 72 UTF-8 bytes.");
        }
    }
}
