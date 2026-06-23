package com.jagath.bitly.util;

import org.springframework.stereotype.Component;

@Component
public class Base62Converter {

    private static final String Chars_allowed = "qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM123456789";
    private static final int base_length = Chars_allowed.length();

    public static String encode(Long input){
        if(input == null || input < 0){
            throw new IllegalArgumentException("url cant be 0 or null");
        }
        if(input == 0){
            return String.valueOf(Chars_allowed.charAt(0)); }
        StringBuilder sb = new StringBuilder();
            while(input > 0){
                sb.append(Chars_allowed.charAt((int)(long) input%base_length));
                input /= base_length; }
        return sb.reverse().toString();
    }
    public static long decode(String input){
         int result = 0;
         for (int i =0 ;i<input.length();i++){
             char c = input.charAt(i);
             int value = Chars_allowed.indexOf(c);
             if (value==-1){
                  throw new IllegalArgumentException("invalid argument");   }
             result = result * base_length + value;
         }
         return result;
    }
}
