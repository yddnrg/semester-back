package com.example.demo.Util;

import java.util.Random;

public class SecretKeyUtil {

    public static String getSecretKey(){

        Random charp = new Random();

        String[] chars = {"a", "b", "c", "d", "e", "f", "g", "h" ,"i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "M", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "!", "@", "#", "$", "%", "^", "&", "*", "(", ")", "1", "2", "3", "4", "5", "6", "7", "8", "9"};

        String[] word = new String[9];
        StringBuffer sb=new StringBuffer();

        for(int i = 0; i < 9;i++) {

            word[i] = chars[charp.nextInt(70)];
            sb.append(word[i]);
        }

        return sb.toString();
    }
}
