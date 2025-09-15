package com.example.myloginapp;

import java.security.MessageDigest;

public class Utils {
    // Hash SHA-256 simple. En producción usar salt + PBKDF2/BCrypt.
    public static String sha256(String base) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(base.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = String.format("%02x", b);
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception ex) {
            ex.printStackTrace();
            return "";
        }
    }
}
