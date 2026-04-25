package com.example.smart_parking.config;

public class JwtUtil {

    public static String generateToken(String email) {
        return email + "-token";
    }
}