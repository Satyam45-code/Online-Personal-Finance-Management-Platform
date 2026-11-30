package com.finance.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilTest {
    @Test
    void storesNonReversibleBcryptHashAndVerifiesPassword() {
        String hash = PasswordUtil.hash("review-two-password");
        assertNotEquals("review-two-password", hash);
        assertTrue(PasswordUtil.isBcryptHash(hash));
        assertTrue(PasswordUtil.matches("review-two-password", hash));
        assertFalse(PasswordUtil.matches("wrong-password", hash));
    }

    @Test
    void recognizesHashedLocalDemoPassword() {
        assertTrue(PasswordUtil.matches(
                "password",
                "$2a$12$eNHlq5hoSaR8s7H3UJSryOuycewM9l3pfiYLWwN2obwTKC5aa90Xq"));
    }

    @Test
    void rejectsPasswordsLongerThanBcryptByteLimit() {
        assertThrows(IllegalArgumentException.class, () -> PasswordUtil.hash("é".repeat(40)));
    }

    @Test
    void rejectsShortPasswordsForNewAccounts() {
        assertThrows(IllegalArgumentException.class, () -> PasswordUtil.hash("short"));
    }

    @Test
    void recognizesLegacyPlaintextOnlyForMigration() {
        assertTrue(PasswordUtil.matchesLegacyPlaintext("oldPassword8", "oldPassword8"));
        assertFalse(PasswordUtil.matchesLegacyPlaintext("wrongPassword", "oldPassword8"));
        assertFalse(PasswordUtil.matchesLegacyPlaintext("password", 
                "$2a$12$eNHlq5hoSaR8s7H3UJSryOuycewM9l3pfiYLWwN2obwTKC5aa90Xq"));
    }
}
