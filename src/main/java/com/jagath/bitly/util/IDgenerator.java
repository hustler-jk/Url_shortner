package com.jagath.bitly.util;

import org.springframework.stereotype.Component;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class IDgenerator {

    private static final SecureRandom random = new SecureRandom();
    private static final Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();

    public String generateShortCode() {
        // 1. Grab the current epoch millisecond timestamp
        long timestamp = System.currentTimeMillis();

        // 2. Generate a cryptographically secure random number
        long randomValue = random.nextLong();

        // 3. Combine them together using a bitwise XOR operation
        long uniqueNumericId = timestamp ^ randomValue;

        // 4. Fast hardware-level bitwise shifting to convert the long into an 8-byte array
        byte[] bytes = new byte[8];
        for (int i = 7; i >= 0; i--) {
            bytes[i] = (byte) (uniqueNumericId & 0xFF);
            uniqueNumericId >>= 8;
        }

        // 5. This native line completely handles browser-safe Base64 compression
        String encodedStr = encoder.encodeToString(bytes);

        // 6. Slice out the first 6 characters for a tight, beautiful token
        return encodedStr.substring(0, 6);
    }
}