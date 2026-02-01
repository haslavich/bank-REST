package com.example.bankcards.util;

import java.util.UUID;

public class CardNumberGenerator {
    public static String generate() {
        return UUID.randomUUID().toString().replaceAll("\\D","").substring(0,16);
    }
}
