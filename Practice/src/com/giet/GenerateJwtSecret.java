package com.giet;
import java.security.SecureRandom;
import java.util.Base64;

public class GenerateJwtSecret {
    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();
        byte[] key = new byte[64]; // 512-bit key
        random.nextBytes(key);
        System.out.println(Base64.getEncoder().encodeToString(key));
    }
}
