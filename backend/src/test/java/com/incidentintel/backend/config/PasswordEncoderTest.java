package com.incidentintel.backend.config;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

class PasswordEncoderTest {

    private final PasswordEncoder encoder = new PasswordConfig().passwordEncoder();

    @Test
    void hashIsNotThePlainPasswordAndLooksLikeBcrypt() {
        String hash = encoder.encode("correct-horse-battery");
        assertNotEquals("correct-horse-battery", hash);
        assertTrue(hash.startsWith("$2a$"));
    }

    @Test
    void samePasswordGivesDifferentHashesBecauseOfSalt() {
        String first = encoder.encode("same-password-1");
        String second = encoder.encode("same-password-1");
        assertNotEquals(first, second);
        assertTrue(encoder.matches("same-password-1", first));
        assertTrue(encoder.matches("same-password-1", second));
    }

    @Test
    void wrongPasswordDoesNotMatch() {
        String hash = encoder.encode("right-password");
        assertFalse(encoder.matches("wrong-password", hash));
    }
}