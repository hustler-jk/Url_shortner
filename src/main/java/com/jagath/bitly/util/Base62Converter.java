package com.jagath.bitly.util;

public class Base62Converter {

    private static final String Chars_allowed = "qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM123456789";
    private static final int base_length = Chars_allowed.length();

    public static String encode(long input){
        StringBuilder sb = new StringBuilder();
        if(input < base_length){
            return String.valueOf(Chars_allowed.charAt(0));
        }while(input > 0){
            sb.append(Chars_allowed.charAt((int) input%base_length));
            input /= base_length; }
        return sb.reverse().toString();
    }
}
