package com.example.bankcards.util;

public class CardMaskUtil {
    public static String mask(String number){
        return "**** **** **** "+number.substring(number.length()-4);
    }
}
