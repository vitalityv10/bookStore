package com.vintoniak.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class PasswordEncoder {
    public String encode(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));

            return Base64.getEncoder().encodeToString(hash);

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Помилка: Алгоритм не знайдено", e);
        }
    }

    public boolean matches(String rawPassword, String encodedPassword) {
        String hashedRaw = encode(rawPassword);
        return hashedRaw.equals(encodedPassword);
    }

}
