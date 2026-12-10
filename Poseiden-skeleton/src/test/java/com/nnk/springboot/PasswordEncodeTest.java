package com.nnk.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class PasswordEncodeTest {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Test
    void encode_shouldProduceHashMatchingRawPassword() {
        String hash = encoder.encode("123456");

        assertNotEquals("123456", hash);
        assertTrue(encoder.matches("123456", hash));
        assertFalse(encoder.matches("wrong", hash));
    }
}