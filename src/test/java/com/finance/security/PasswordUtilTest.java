package com.finance.security;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PasswordUtilTest {
 @Test void storesNonReversibleBcryptHashAndVerifiesPassword(){String hash=PasswordUtil.hash("review-two-password");assertNotEquals("review-two-password",hash);assertTrue(hash.startsWith("$2a$12$"));assertTrue(PasswordUtil.matches("review-two-password",hash));assertFalse(PasswordUtil.matches("wrong-password",hash));}
 @Test void recognizesHashedLocalDemoPassword(){assertTrue(PasswordUtil.matches("password","$2a$12$eNHlq5hoSaR8s7H3UJSryOuycewM9l3pfiYLWwN2obwTKC5aa90Xq"));}
 @Test void rejectsShortPasswords(){assertThrows(IllegalArgumentException.class,()->PasswordUtil.hash("short"));}
}
